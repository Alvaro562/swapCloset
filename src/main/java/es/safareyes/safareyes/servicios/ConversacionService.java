package es.safareyes.safareyes.servicios;
import es.safareyes.safareyes.modelos.*;
import es.safareyes.safareyes.repositorios.*;
import es.safareyes.safareyes.dto.request.*;
import es.safareyes.safareyes.dto.response.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.*;
import java.time.*;
import java.util.*;
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ConversacionService {
    private final iSolicitudRepository solicitudes;
    private final iSolicitudPrendaRepository enlaces;
    private final iMensajeRepository mensajes;
    private final iValoracionRepository valoraciones;
    private final iPerfilRepository perfiles;
    private final NotificacionService notificaciones;
    private Solicitud solicitud(Integer id) {
        return solicitudes.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    private Integer otro(Solicitud s, Integer usuario) {
        Integer solicitante = s.getIdSolicitante();
        Integer propietario = enlaces.findByIdIdSolicitud(s.getId()).stream()
            .map(e -> e.getPrenda().getPerfil().getId()).filter(p -> !p.equals(solicitante)).findFirst()
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Solicitud incompleta"));
        if (usuario.equals(solicitante)) return propietario;
        if (usuario.equals(propietario)) return solicitante;
        throw new ResponseStatusException(HttpStatus.FORBIDDEN);
    }
    private MensajeResponse respuesta(Mensaje m) {
        return new MensajeResponse(m.getId(), m.getIdEmisor(), m.getIdReceptor(), m.getContenido(), m.getFechaEnvio(), m.getHoraEnvio());
    }
    @Transactional
    public MensajeResponse enviar(Integer id, Integer usuario, MensajeRequest r) {
        Solicitud s = solicitud(id);
        Integer receptor = otro(s, usuario);
        if (List.of("rechazada", "cancelada", "caducada").contains(s.getEstado()))
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY);
        Mensaje m = new Mensaje();
        m.setSolicitud(s); m.setIdEmisor(usuario); m.setIdReceptor(receptor);
        m.setContenido(r.contenido()); m.setFechaEnvio(LocalDate.now()); m.setHoraEnvio(LocalTime.now());
        m = mensajes.save(m);
        notificaciones.crear(receptor, "mensaje", "Has recibido un mensaje", id);
        return respuesta(m);
    }
    public Page<MensajeResponse> listar(Integer id, Integer usuario, Pageable pageable) {
        otro(solicitud(id), usuario);
        return mensajes.findBySolicitudIdOrderByFechaEnvioAscHoraEnvioAsc(id, pageable).map(this::respuesta);
    }
    @Transactional
    public ValoracionResponse valorar(Integer id, Integer usuario, ValoracionRequest r) {
        Solicitud s = solicitud(id);
        Integer receptor = otro(s, usuario);
        if (!"finalizada".equals(s.getEstado())) throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY);
        if (valoraciones.existsBySolicitudIdAndAutorId(id, usuario)) throw new ResponseStatusException(HttpStatus.CONFLICT);
        Valoracion v = new Valoracion();
        v.setSolicitud(s); v.setAutor(perfiles.findById(usuario).orElseThrow());
        v.setValorado(perfiles.findById(receptor).orElseThrow()); v.setPuntuacion(r.puntuacion());
        v.setComentario(r.comentario()); v.setFecha(LocalDateTime.now());
        v = valoraciones.save(v);
        notificaciones.crear(receptor, "valoracion", "Has recibido una valoracion", id);
        return new ValoracionResponse(v.getId(), usuario, receptor, v.getPuntuacion(), v.getComentario());
    }
}
