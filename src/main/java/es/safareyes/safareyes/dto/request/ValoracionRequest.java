package es.safareyes.safareyes.dto.request;
import jakarta.validation.constraints.*;
public record ValoracionRequest(@NotNull @Min(1) @Max(5) Integer puntuacion, String comentario) {}
