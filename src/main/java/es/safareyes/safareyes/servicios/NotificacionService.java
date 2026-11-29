package es.safareyes.safareyes.servicios;
import es.safareyes.safareyes.modelos.Notificacion;
import es.safareyes.safareyes.repositorios.iNotificacionRepository;
import es.safareyes.safareyes.dto.response.NotificacionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class NotificacionService {
    private final iNotificacionRepository repositorio;
    private NotificacionResponse respuesta(Notificacion n) {
        return new NotificacionResponse(n.getId(), n.getTipo(), n.getMensaje(), n.getIdRecurso(), n.getLeida(), n.getFecha());
    }
    @Transactional
    public void crear(Integer perfil, String tipo, String mensaje, Integer recurso) {
        Notificacion n = new Notificacion();
        n.setIdPerfil(perfil);
        n.setTipo(tipo);
        n.setMensaje(mensaje);
        n.setIdRecurso(recurso);
        n.setLeida(false);
        n.setFecha(LocalDateTime.now());
        repositorio.save(n);
    }
    @Transactional
    public void crearUnaVez(Integer perfil, String tipo, String mensaje, Integer recurso) {
        if (!repositorio.existsByIdPerfilAndTipoAndIdRecurso(perfil, tipo, recurso)) crear(perfil, tipo, mensaje, recurso);
    }
    public Page<NotificacionResponse> listar(Integer perfil, Boolean leida, Pageable pagina) {
        return (leida == null ? repositorio.findByIdPerfil(perfil, pagina) : repositorio.findByIdPerfilAndLeida(perfil, leida, pagina)).map(this::respuesta);
    }
    @Transactional
    public NotificacionResponse marcar(Integer id, Integer perfil) {
        Notificacion n = repositorio.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        if (!n.getIdPerfil().equals(perfil)) throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        n.setLeida(true);
        return respuesta(repositorio.save(n));
    }
}
