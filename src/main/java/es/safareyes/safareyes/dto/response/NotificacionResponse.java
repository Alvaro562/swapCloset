package es.safareyes.safareyes.dto.response;
import java.time.LocalDateTime;
public record NotificacionResponse(Integer id, String tipo, String mensaje, Integer idRecurso, Boolean leida, LocalDateTime fecha) {}
