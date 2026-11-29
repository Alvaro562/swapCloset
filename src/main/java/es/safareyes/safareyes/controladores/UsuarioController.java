package es.safareyes.safareyes.controladores;
import es.safareyes.safareyes.servicios.UsuarioService;
import es.safareyes.safareyes.dto.request.PerfilRequest;
import es.safareyes.safareyes.dto.response.PerfilResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@io.swagger.v3.oas.annotations.tags.Tag(name="Usuario")
@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService servicio;
    @io.swagger.v3.oas.annotations.Operation(summary="Consultar usuario")
    @GetMapping("/{id}")
    public PerfilResponse buscar(@PathVariable Integer id) {
        return servicio.buscar(id);
    }
    // Identidad provisional para pruebas locales; sustituir por JWT.
    @io.swagger.v3.oas.annotations.Operation(summary="Consultar usuario")
    @GetMapping("/afines")
    public List<PerfilResponse> afines(@org.springframework.security.core.annotation.AuthenticationPrincipal(expression = "subject") String identidad) {
        return servicio.afines(Integer.valueOf(identidad));
    }
    @io.swagger.v3.oas.annotations.Operation(summary="Actualizar usuario")
    @PutMapping("/me")
    public PerfilResponse modificar(@org.springframework.security.core.annotation.AuthenticationPrincipal(expression = "subject") String identidad, @Valid @RequestBody PerfilRequest request) {
        return servicio.modificar(Integer.valueOf(identidad), request);
    }
}
