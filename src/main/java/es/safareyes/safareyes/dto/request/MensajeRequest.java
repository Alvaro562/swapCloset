package es.safareyes.safareyes.dto.request;
import jakarta.validation.constraints.*;
public record MensajeRequest(@NotBlank @Size(max = 1000) String contenido) {}
