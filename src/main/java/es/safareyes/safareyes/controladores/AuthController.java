package es.safareyes.safareyes.controladores;
import es.safareyes.safareyes.dto.request.*;
import es.safareyes.safareyes.dto.response.AuthResponse;
import es.safareyes.safareyes.servicios.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
@io.swagger.v3.oas.annotations.tags.Tag(name="Auth")
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService servicio;
    @io.swagger.v3.oas.annotations.Operation(summary="Crear auth")
    @PostMapping("/login") public AuthResponse login(@Valid @RequestBody LoginRequest r) { return servicio.login(r); }
    @io.swagger.v3.oas.annotations.Operation(summary="Crear auth")
    @PostMapping("/registro") public ResponseEntity<AuthResponse> registro(@Valid @RequestBody RegistroRequest r) { return ResponseEntity.status(201).body(servicio.registro(r)); }
}
