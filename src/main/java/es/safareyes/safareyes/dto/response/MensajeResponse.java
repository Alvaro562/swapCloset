package es.safareyes.safareyes.dto.response;
import java.time.*;
public record MensajeResponse(Integer id, Integer idEmisor, Integer idReceptor, String contenido, LocalDate fechaEnvio, LocalTime horaEnvio) {}
