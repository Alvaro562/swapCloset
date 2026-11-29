package es.safareyes.safareyes.controladores;

import es.safareyes.safareyes.dto.request.*;
import es.safareyes.safareyes.dto.response.SolicitudResponse;
import es.safareyes.safareyes.servicios.SolicitudService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.net.URI;
@RestController
@RequestMapping("/api/v1/solicitudes")
@RequiredArgsConstructor
public class SolicitudController {
    private final SolicitudService servicio;
    @PostMapping
    public ResponseEntity<SolicitudResponse> crear(@org.springframework.security.core.annotation.AuthenticationPrincipal(expression = "subject") String identidad, @Valid @RequestBody SolicitudRequest request) {
        SolicitudResponse respuesta = servicio.crear(Integer.valueOf(identidad), request);
        return ResponseEntity.created(URI.create("/api/v1/solicitudes/" + respuesta.id())).body(respuesta);
    }
    @GetMapping
    public List<SolicitudResponse> listar(@org.springframework.security.core.annotation.AuthenticationPrincipal(expression = "subject") String identidad, @RequestParam(defaultValue="enviadas") String bandeja, @RequestParam(required=false) String estado) {
        return servicio.listar(Integer.valueOf(identidad), bandeja, estado);
    }
    @PatchMapping("/{id}/estado")
    public SolicitudResponse cambiar(@PathVariable Integer id, @org.springframework.security.core.annotation.AuthenticationPrincipal(expression = "subject") String identidad, @Valid @RequestBody EstadoSolicitudRequest request) {
        return servicio.cambiar(id, Integer.valueOf(identidad), request.estado());
    }
}
