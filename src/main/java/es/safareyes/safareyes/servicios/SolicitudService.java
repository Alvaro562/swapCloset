package es.safareyes.safareyes.servicios;

import es.safareyes.safareyes.modelos.*;
import es.safareyes.safareyes.repositorios.*;
import es.safareyes.safareyes.dto.request.SolicitudRequest;
import es.safareyes.safareyes.dto.response.SolicitudResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.time.*;
import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SolicitudService {
    private final iSolicitudRepository solicitudes;
    private final iSolicitudPrendaRepository enlaces;
    private final iPrendaRepository prendas;
    private final iPerfilRepository perfiles;
    private final NotificacionService notificaciones;

    private ResponseStatusException error(HttpStatus estado, String mensaje) {
        return new ResponseStatusException(estado, mensaje);
    }
    private Prenda prenda(Integer id) {
        return prendas.findById(id).orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Prenda inexistente"));
    }
    private SolicitudResponse respuesta(Solicitud s) {
        return new SolicitudResponse(s.getId(), s.getIdSolicitante(), s.getTipoSolicitud(),
            s.getEstado(), s.getFechaInicio(), s.getFechaFin(), enlaces.findByIdIdSolicitud(s.getId())
                .stream().map(e -> e.getPrenda().getId()).toList());
    }
    private void enlazar(Solicitud s, Prenda p) {
        enlaces.save(new SolicitudPrenda(new SolicitudPrendaId(s.getId(), p.getId()), s, p));
    }
    @Transactional
    public SolicitudResponse crear(Integer usuarioId, SolicitudRequest r) {
        perfiles.findById(usuarioId).orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Perfil inexistente"));
        Prenda p = prenda(r.prendaId());
        if (p.getPerfil().getId().equals(usuarioId) || !Boolean.TRUE.equals(p.getDisponibilidad()))
            throw error(HttpStatus.UNPROCESSABLE_ENTITY, "Prenda propia o no disponible");
        for (SolicitudPrenda e : enlaces.findByPrendaId(p.getId())) {
            Solicitud s = e.getSolicitud();
            if (s.getIdSolicitante().equals(usuarioId) && "pendiente".equals(s.getEstado()))
                throw error(HttpStatus.CONFLICT, "Solicitud pendiente duplicada");
        }
        Prenda ofrecida = null;
        if ("prestamo".equals(r.tipoSolicitud())) {
            if (!Boolean.TRUE.equals(p.getPermitePrestamo()) || r.fechaInicio() == null || r.fechaFin() == null
                || r.fechaInicio().isBefore(LocalDate.now()) || !r.fechaFin().isAfter(r.fechaInicio())
                || r.fechaFin().isAfter(r.fechaInicio().plusDays(30)) || r.prendaOfrecidaId() != null)
                throw error(HttpStatus.UNPROCESSABLE_ENTITY, "Prestamo no valido");
            if (solicitudes.countByIdSolicitanteAndTipoSolicitudAndEstadoIn(usuarioId, "prestamo", List.of("aceptada", "retrasada")) >= 3)
                throw error(HttpStatus.UNPROCESSABLE_ENTITY, "Limite de prestamos");
        } else if ("intercambio".equals(r.tipoSolicitud())) {
            if (!Boolean.TRUE.equals(p.getPermiteIntercambio()) || r.prendaOfrecidaId() == null || r.fechaInicio() != null || r.fechaFin() != null)
                throw error(HttpStatus.UNPROCESSABLE_ENTITY, "Intercambio no valido");
            ofrecida = prenda(r.prendaOfrecidaId());
            if (!ofrecida.getPerfil().getId().equals(usuarioId) || !Boolean.TRUE.equals(ofrecida.getDisponibilidad()) || !Boolean.TRUE.equals(ofrecida.getPermiteIntercambio()))
                throw error(HttpStatus.UNPROCESSABLE_ENTITY, "Prenda ofrecida no valida");
        } else throw error(HttpStatus.BAD_REQUEST, "Tipo no valido");
        Solicitud s = new Solicitud();
        s.setIdSolicitante(usuarioId); s.setTipoSolicitud(r.tipoSolicitud()); s.setEstado("pendiente");
        s.setFechaCreacion(LocalDateTime.now()); s.setFechaInicio(r.fechaInicio()); s.setFechaFin(r.fechaFin());
        s = solicitudes.save(s); enlazar(s, p); if (ofrecida != null) enlazar(s, ofrecida);
        notificaciones.crear(p.getPerfil().getId(), "solicitud", "Has recibido una solicitud", s.getId());
        return respuesta(s);
    }
    public List<SolicitudResponse> listar(Integer usuarioId, String bandeja, String estado) {
        return solicitudes.findAll().stream().filter(s -> {
            if ("enviadas".equals(bandeja)) return s.getIdSolicitante().equals(usuarioId);
            return !s.getIdSolicitante().equals(usuarioId) && enlaces.findByIdIdSolicitud(s.getId()).stream()
                .anyMatch(e -> e.getPrenda().getPerfil().getId().equals(usuarioId));
        }).filter(s -> estado == null || estado.equals(s.getEstado())).map(this::respuesta).toList();
    }
    @Transactional
    public SolicitudResponse cambiar(Integer id, Integer usuarioId, String estado) {
        Solicitud s = solicitudes.findById(id).orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Solicitud inexistente"));
        List<Prenda> lista = enlaces.findByIdIdSolicitud(id).stream().map(SolicitudPrenda::getPrenda).toList();
        boolean solicitante = s.getIdSolicitante().equals(usuarioId);
        boolean propietario = !solicitante && lista.stream().anyMatch(p -> p.getPerfil().getId().equals(usuarioId));
        if (!solicitante && !propietario) throw error(HttpStatus.FORBIDDEN, "No eres participante");
        if ("pendiente".equals(s.getEstado())) {
            if ("cancelada".equals(estado) && solicitante) { }
            else if ("rechazada".equals(estado) && propietario) { }
            else if ("aceptada".equals(estado) && propietario) {
                if (lista.size() != ("intercambio".equals(s.getTipoSolicitud()) ? 2 : 1) || lista.stream().anyMatch(p -> !Boolean.TRUE.equals(p.getDisponibilidad())))
                    throw error(HttpStatus.UNPROCESSABLE_ENTITY, "Prendas incompletas o no disponibles");
                if ("prestamo".equals(s.getTipoSolicitud()) && solicitudes.countByIdSolicitanteAndTipoSolicitudAndEstadoIn(s.getIdSolicitante(), "prestamo", List.of("aceptada", "retrasada")) >= 3)
                    throw error(HttpStatus.UNPROCESSABLE_ENTITY, "Limite de prestamos");
                for (Prenda p : lista) {
                    p.setDisponibilidad(false); prendas.save(p);
                    for (SolicitudPrenda e : enlaces.findByPrendaId(p.getId())) {
                        Solicitud otra = e.getSolicitud();
                        if (!otra.getId().equals(id) && "pendiente".equals(otra.getEstado())) {
                            otra.setEstado("rechazada"); otra.setFechaRespuesta(LocalDateTime.now()); solicitudes.save(otra);
                        }
                    }
                }
            } else throw error(HttpStatus.UNPROCESSABLE_ENTITY, "Transicion no valida");
        } else if (List.of("aceptada", "retrasada").contains(s.getEstado()) && "finalizada".equals(estado) && propietario) {
            if ("intercambio".equals(s.getTipoSolicitud())) {
                if (lista.size() != 2) throw error(HttpStatus.UNPROCESSABLE_ENTITY, "Intercambio incompleto");
                Perfil primero = lista.get(0).getPerfil();
                lista.get(0).setPerfil(lista.get(1).getPerfil()); lista.get(1).setPerfil(primero);
            }
            for (Prenda p : lista) { p.setDisponibilidad(true); prendas.save(p); }
        } else throw error(HttpStatus.UNPROCESSABLE_ENTITY, "Transicion no valida");
        s.setEstado(estado); s.setFechaRespuesta(LocalDateTime.now());
        if (List.of("aceptada", "rechazada").contains(estado))
            notificaciones.crear(s.getIdSolicitante(), estado, "Tu solicitud ha sido " + estado, id);
        return respuesta(solicitudes.save(s));
    }
}
