package es.safareyes.safareyes.controladores;

import es.safareyes.safareyes.dto.response.FotoResponse;
import es.safareyes.safareyes.servicios.FotoService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.net.URI;

@io.swagger.v3.oas.annotations.tags.Tag(name="Foto")
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class FotoController {
    private final FotoService fotoService;

    @io.swagger.v3.oas.annotations.Operation(summary="Crear foto")

    @PostMapping(value = "/prendas/{id}/fotos", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<FotoResponse> subir(@PathVariable Integer id,
            @org.springframework.security.core.annotation.AuthenticationPrincipal(expression = "subject") String identidad, @RequestParam("archivo") MultipartFile archivo) {
        FotoResponse foto = fotoService.subir(id, Integer.valueOf(identidad), archivo);
        return ResponseEntity.created(URI.create(foto.url())).body(foto);
    }

    @io.swagger.v3.oas.annotations.Operation(summary="Consultar foto")

    @GetMapping("/fotos/{id}")
    public ResponseEntity<Resource> descargar(@PathVariable Integer id) {
        Resource recurso = fotoService.descargar(id);
        String nombre = recurso.getFilename();
        MediaType tipo = nombre.endsWith(".png") ? MediaType.IMAGE_PNG :
                nombre.endsWith(".webp") ? MediaType.parseMediaType("image/webp") : MediaType.IMAGE_JPEG;
        return ResponseEntity.ok().contentType(tipo).body(recurso);
    }
}
