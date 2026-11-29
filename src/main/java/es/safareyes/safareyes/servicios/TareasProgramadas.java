package es.safareyes.safareyes.servicios;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.scheduling.annotation.Scheduled;
@Component
@RequiredArgsConstructor
public class TareasProgramadas {
    private final TareasSolicitudService servicio;
    @Scheduled(cron = "${app.tareas.cron:0 0 8 * * *}", zone = "Europe/Madrid")
    public void revisarSolicitudes() {
        servicio.revisar();
    }
}
