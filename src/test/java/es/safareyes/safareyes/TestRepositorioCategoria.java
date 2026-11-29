package es.safareyes.safareyes;

import es.safareyes.safareyes.repositorios.iCategoriaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
public class TestRepositorioCategoria {

    @Autowired
    private iCategoriaRepository repository;

    @Test
    void existePorNombre() {

        boolean existe =
                repository.existsByNombreIgnoreCase("Camisetas y Tops");

        assertTrue(existe);
    }
}