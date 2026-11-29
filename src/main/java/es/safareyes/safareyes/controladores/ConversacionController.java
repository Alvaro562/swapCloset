package es.safareyes.safareyes.controladores;
import es.safareyes.safareyes.servicios.ConversacionService;
import es.safareyes.safareyes.dto.request.*;
import es.safareyes.safareyes.dto.response.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@io.swagger.v3.oas.annotations.tags.Tag(name="Conversacion")
@RestController
@RequestMapping("/api/v1/solicitudes/{id}")
@RequiredArgsConstructor
public class ConversacionController {
    private final ConversacionService servicio;
    @io.swagger.v3.oas.annotations.Operation(summary="Crear conversacion")
    @PostMapping("/mensajes")
    public ResponseEntity<MensajeResponse> enviar(@PathVariable Integer id, @org.springframework.security.core.annotation.AuthenticationPrincipal(expression = "subject") String identidad, @Valid @RequestBody MensajeRequest request) {
        return ResponseEntity.status(201).body(servicio.enviar(id, Integer.valueOf(identidad), request));
    }
    @org.springframework.security.access.prepost.PreAuthorize("isAuthenticated()")
    @io.swagger.v3.oas.annotations.Operation(summary="Consultar conversacion")
    @GetMapping("/mensajes")
    public Page<MensajeResponse> listar(@PathVariable Integer id, @org.springframework.security.core.annotation.AuthenticationPrincipal(expression = "subject") String identidad, Pageable pageable) {
        return servicio.listar(id, Integer.valueOf(identidad), pageable);
    }
    @io.swagger.v3.oas.annotations.Operation(summary="Crear conversacion")
    @PostMapping("/valoraciones")
    public ResponseEntity<ValoracionResponse> valorar(@PathVariable Integer id, @org.springframework.security.core.annotation.AuthenticationPrincipal(expression = "subject") String identidad, @Valid @RequestBody ValoracionRequest request) {
        return ResponseEntity.status(201).body(servicio.valorar(id, Integer.valueOf(identidad), request));
    }
}
