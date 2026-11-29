package es.safareyes.safareyes.dto.request;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record RegistroRequest(@NotBlank @Size(max=50) String username,
 @NotBlank @Size(min=8,max=72) String contrasena, @NotBlank @Email @Size(max=255) String email,
 @NotBlank @Size(max=100) String nombre, @NotBlank @Size(max=100) String apellido1,
 @NotNull @Past LocalDate fechaNacimiento) {}
