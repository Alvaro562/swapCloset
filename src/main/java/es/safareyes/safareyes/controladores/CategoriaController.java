package es.safareyes.safareyes.controladores;

import es.safareyes.safareyes.dto.request.CategoriaRequest;
import es.safareyes.safareyes.dto.response.CategoriaResponse;
import es.safareyes.safareyes.modelos.Categoria;
import es.safareyes.safareyes.repositorios.iCategoriaRepository;
import es.safareyes.safareyes.repositorios.iPrendaRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final iCategoriaRepository categoriaRepository;
    private final iPrendaRepository prendaRepository;

    public CategoriaController(
            iCategoriaRepository categoriaRepository,
            iPrendaRepository prendaRepository) {

        this.categoriaRepository = categoriaRepository;
        this.prendaRepository = prendaRepository;
    }

    @GetMapping
    public List<CategoriaResponse> listarCategorias() {

        return categoriaRepository.findAll()
                .stream()
                .map(this::convertirResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponse> buscarCategoria(
            @PathVariable Integer id) {

        return categoriaRepository.findById(id)
                .map(this::convertirResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CategoriaResponse> crearCategoria(
            @Valid @RequestBody CategoriaRequest request) {

        if (categoriaRepository.existsByNombreIgnoreCase(
                request.nombre())) {

            return ResponseEntity.status(409).build();
        }

        Categoria categoria = new Categoria();

        categoria.setNombre(request.nombre());

        Categoria nuevaCategoria =
                categoriaRepository.save(categoria);

        return ResponseEntity.status(201)
                .body(convertirResponse(nuevaCategoria));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaResponse> modificarCategoria(
            @PathVariable Integer id,
            @Valid @RequestBody CategoriaRequest request) {

        return categoriaRepository.findById(id)
                .map(categoriaExistente -> {

                    if (!categoriaExistente.getNombre()
                            .equalsIgnoreCase(request.nombre()) &&
                            categoriaRepository.existsByNombreIgnoreCase(
                                    request.nombre())) {

                        return ResponseEntity.status(409)
                                .<CategoriaResponse>build();
                    }

                    categoriaExistente.setNombre(
                            request.nombre());

                    Categoria categoriaActualizada =
                            categoriaRepository.save(categoriaExistente);

                    return ResponseEntity.ok(
                            convertirResponse(categoriaActualizada));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCategoria(
            @PathVariable Integer id) {

        if (!categoriaRepository.existsById(id)) {

            return ResponseEntity.notFound().build();
        }

        if (prendaRepository.existsByCategoria_Id(id)) {

            return ResponseEntity.status(409).build();
        }

        categoriaRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }

    private CategoriaResponse convertirResponse(
            Categoria categoria) {

        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNombre()
        );
    }
}