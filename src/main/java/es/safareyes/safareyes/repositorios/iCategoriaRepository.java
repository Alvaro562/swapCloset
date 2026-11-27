package es.safareyes.safareyes.repositorios;

import es.safareyes.safareyes.modelos.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface iCategoriaRepository extends JpaRepository<Categoria, Integer> {

    boolean existsByNombreIgnoreCase(String nombre);

}