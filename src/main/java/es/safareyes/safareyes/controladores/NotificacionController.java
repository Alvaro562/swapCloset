package es.safareyes.safareyes.controladores;
import es.safareyes.safareyes.servicios.NotificacionService;
import es.safareyes.safareyes.dto.response.NotificacionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
@io.swagger.v3.oas.annotations.tags.Tag(name="Notificacion")
@RestController
@RequestMapping("/api/v1/notificaciones")
@RequiredArgsConstructor
public class NotificacionController {
    private final NotificacionService servicio;
    @org.springframework.security.access.prepost.PreAuthorize("isAuthenticated()")
    @io.swagger.v3.oas.annotations.Operation(summary="Consultar notificacion")
    @GetMapping
    public Page<NotificacionResponse> listar(@org.springframework.security.core.annotation.AuthenticationPrincipal(expression = "subject") String identidad, @RequestParam(required = false) Boolean leida, @PageableDefault(sort = "fecha", direction = Sort.Direction.DESC) Pageable pagina) {
        return servicio.listar(Integer.valueOf(identidad), leida, pagina);
    }
    @io.swagger.v3.oas.annotations.Operation(summary="Modificar notificacion")
    @PatchMapping("/{id}/leida")
    public NotificacionResponse marcar(@PathVariable Integer id, @org.springframework.security.core.annotation.AuthenticationPrincipal(expression = "subject") String identidad) {
        return servicio.marcar(id, Integer.valueOf(identidad));
    }
}
