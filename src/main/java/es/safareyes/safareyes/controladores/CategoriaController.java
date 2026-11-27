package es.safareyes.safareyes.controladores;

import es.safareyes.safareyes.modelos.Categoria;
import es.safareyes.safareyes.repositorios.iCategoriaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final iCategoriaRepository categoriaRepository;

    public CategoriaController(iCategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping
    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }
}