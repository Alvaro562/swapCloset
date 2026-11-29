package es.safareyes.safareyes.controladores;
import es.safareyes.safareyes.dto.response.ActividadCategoriaDto;
import es.safareyes.safareyes.servicios.InformeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.util.List;
@io.swagger.v3.oas.annotations.tags.Tag(name="Informe")
@RestController
@RequestMapping("/api/v1/informes")
@RequiredArgsConstructor
public class InformeController {
    private final InformeService servicio;
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('ADMIN','MODERADOR')")
    @io.swagger.v3.oas.annotations.Operation(summary="Consultar informe")
    @GetMapping("/actividad")
    public List<ActividadCategoriaDto> actividad(@org.springframework.security.core.annotation.AuthenticationPrincipal(expression = "subject") String identidad,
        @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate desde,
        @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate hasta) {
        return servicio.actividad(Integer.valueOf(identidad),desde,hasta);
    }
}
