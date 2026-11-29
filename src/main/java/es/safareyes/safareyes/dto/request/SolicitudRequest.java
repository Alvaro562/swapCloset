package es.safareyes.safareyes.dto.request;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record SolicitudRequest(@NotNull Integer prendaId, Integer prendaOfrecidaId,
    @NotBlank String tipoSolicitud, LocalDate fechaInicio, LocalDate fechaFin) {}
