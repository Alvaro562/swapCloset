package es.safareyes.safareyes.controladores;

import es.safareyes.safareyes.modelos.Categoria;
import es.safareyes.safareyes.repositorios.iCategoriaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import es.safareyes.safareyes.repositorios.iPrendaRepository;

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
    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> buscarCategoria(
            @PathVariable Integer id) {

        return categoriaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Categoria> crearCategoria(
            @RequestBody Categoria categoria) {

        if (categoria.getNombre() == null ||
                categoria.getNombre().isBlank()) {

            return ResponseEntity.badRequest().build();
        }

        if (categoriaRepository.existsByNombreIgnoreCase(
                categoria.getNombre())) {

            return ResponseEntity.status(409).build();
        }

        Categoria nuevaCategoria = categoriaRepository.save(categoria);

        return ResponseEntity.status(201).body(nuevaCategoria);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Categoria> modificarCategoria(
            @PathVariable Integer id,
            @RequestBody Categoria categoria) {

        if (categoria.getNombre() == null ||
                categoria.getNombre().isBlank()) {

            return ResponseEntity.badRequest().build();
        }

        return categoriaRepository.findById(id)
                .map(categoriaExistente -> {

                    if (!categoriaExistente.getNombre()
                            .equalsIgnoreCase(categoria.getNombre()) &&
                            categoriaRepository.existsByNombreIgnoreCase(
                                    categoria.getNombre())) {

                        return ResponseEntity.status(409)
                                .<Categoria>build();
                    }

                    categoriaExistente.setNombre(categoria.getNombre());

                    Categoria categoriaActualizada =
                            categoriaRepository.save(categoriaExistente);

                    return ResponseEntity.ok(categoriaActualizada);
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
}