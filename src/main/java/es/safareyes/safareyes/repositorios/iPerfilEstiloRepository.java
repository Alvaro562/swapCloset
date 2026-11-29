package es.safareyes.safareyes.repositorios;

import es.safareyes.safareyes.modelos.PerfilEstilo;
import es.safareyes.safareyes.modelos.PerfilEstiloId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface iPerfilEstiloRepository extends JpaRepository<PerfilEstilo, PerfilEstiloId> {

    List<PerfilEstilo> findByIdIdPerfil(Integer idPerfil);
    long countByIdIdPerfil(Integer idPerfil);
    boolean existsByIdIdPerfilAndIdIdEstilo(Integer idPerfil, Integer idEstilo);

    @Query("SELECT u.id FROM Usuario u, PerfilEstilo pe WHERE u.idPerfil = pe.perfil.id AND pe.perfil.id <> :perfil AND pe.estilo.id IN (SELECT propio.estilo.id FROM PerfilEstilo propio WHERE propio.perfil.id = :perfil) GROUP BY u.id ORDER BY COUNT(pe) DESC, u.id ASC")
    List<Integer> buscarAfines(@Param("perfil") Integer perfil);

}
