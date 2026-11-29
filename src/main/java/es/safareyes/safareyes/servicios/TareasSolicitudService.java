package es.safareyes.safareyes.servicios;
import es.safareyes.safareyes.modelos.Solicitud;
import es.safareyes.safareyes.repositorios.iSolicitudRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
@Service
@RequiredArgsConstructor
public class TareasSolicitudService {
    private final iSolicitudRepository solicitudes;
    private final NotificacionService notificaciones;
    @Transactional
    public void revisar() {
        LocalDate hoy = LocalDate.now();
        for (Solicitud s : solicitudes.findByEstadoAndFechaCreacionBefore("pendiente", LocalDateTime.now().minusDays(7))) {
            s.setEstado("caducada");
            s.setFechaRespuesta(LocalDateTime.now());
            solicitudes.save(s);
            notificaciones.crearUnaVez(s.getIdSolicitante(), "caducada", "Tu solicitud ha caducado", s.getId());
        }
        for (Solicitud s : solicitudes.findByTipoSolicitudAndEstadoAndFechaFinLessThan("prestamo", "aceptada", hoy)) {
            s.setEstado("retrasada");
            solicitudes.save(s);
            notificaciones.crearUnaVez(s.getIdSolicitante(), "retrasada", "Tu prestamo esta retrasado", s.getId());
        }
        for (Solicitud s : solicitudes.findByTipoSolicitudAndEstadoAndFechaFin("prestamo", "aceptada", hoy.plusDays(1))) {
            notificaciones.crearUnaVez(s.getIdSolicitante(), "recordatorio", "Manana debes devolver la prenda", s.getId());
        }
    }
}
