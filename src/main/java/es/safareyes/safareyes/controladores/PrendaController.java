package es.safareyes.safareyes.controladores;

import es.safareyes.safareyes.dto.request.PrendaRequest;
import es.safareyes.safareyes.dto.response.PrendaResponse;
import es.safareyes.safareyes.servicios.PrendaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;

@RestController
@RequestMapping("/api/v1/prendas")
@RequiredArgsConstructor
public class PrendaController {

    private final PrendaService service;

    @GetMapping
    public Page<PrendaResponse> listar(
            @RequestParam(required = false) Integer categoria,
            @RequestParam(required = false) String talla,
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) String ciudad,
            @RequestParam(required = false) Boolean prestamo,
            @RequestParam(required = false) Boolean intercambio,
            @PageableDefault(sort = "fechaPublicacion", direction = Sort.Direction.DESC)
            Pageable pageable) {
        return service.listar(categoria, talla, estado, ciudad,
                prestamo, intercambio, pageable);
    }

    @GetMapping("/{id}")
    public PrendaResponse buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<PrendaResponse> crear(@org.springframework.security.core.annotation.AuthenticationPrincipal org.springframework.security.oauth2.jwt.Jwt jwt, @Valid @RequestBody PrendaRequest request) {
        PrendaResponse respuesta = service.crear(request, Integer.valueOf(jwt.getSubject()));
        return ResponseEntity.created(URI.create("/api/v1/prendas/" + respuesta.id()))
                .body(respuesta);
    }

    @PutMapping("/{id}")
    public PrendaResponse modificar(@PathVariable Integer id,
            @Valid @RequestBody PrendaRequest request, @org.springframework.security.core.annotation.AuthenticationPrincipal org.springframework.security.oauth2.jwt.Jwt jwt) {
        return service.modificar(id, request, Integer.valueOf(jwt.getSubject()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> retirar(@PathVariable Integer id, @org.springframework.security.core.annotation.AuthenticationPrincipal org.springframework.security.oauth2.jwt.Jwt jwt) {
        service.retirar(id, Integer.valueOf(jwt.getSubject()), jwt.getClaimAsStringList("roles").stream().anyMatch(r -> r.equals("ADMIN") || r.equals("MODERADOR")));
        return ResponseEntity.noContent().build();
    }
}
