package es.safareyes.safareyes.dto.request;
import jakarta.validation.constraints.*;
public record LoginRequest(@NotBlank String username, @NotBlank String contrasena) {}
