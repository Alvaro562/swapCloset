package es.safareyes.safareyes;

import es.safareyes.safareyes.controladores.CategoriaController;
import es.safareyes.safareyes.dto.response.CategoriaResponse;
import es.safareyes.safareyes.modelos.Categoria;
import es.safareyes.safareyes.repositorios.iCategoriaRepository;
import es.safareyes.safareyes.repositorios.iPrendaRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TestControladorCategoria {

    @Test
    void listarCategorias() {

        iCategoriaRepository categoriaRepository =
                mock(iCategoriaRepository.class);

        iPrendaRepository prendaRepository =
                mock(iPrendaRepository.class);

        CategoriaController controlador =
                new CategoriaController(
                        categoriaRepository,
                        prendaRepository
                );

        Categoria categoria = new Categoria();

        categoria.setId(1);
        categoria.setNombre("Camisetas y Tops");

        when(categoriaRepository.findAll())
                .thenReturn(List.of(categoria));

        List<CategoriaResponse> resultado =
                controlador.listarCategorias();

        assertEquals(1, resultado.size());

        assertEquals(
                1,
                resultado.get(0).id()
        );

        assertEquals(
                "Camisetas y Tops",
                resultado.get(0).nombre()
        );

        verify(categoriaRepository).findAll();
    }
}