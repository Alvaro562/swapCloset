package es.safareyes.safareyes.repositorios;
import es.safareyes.safareyes.modelos.Prenda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;
public interface iInformeRepository extends JpaRepository<Prenda,Integer> {
    @Query(value = """
        SELECT CAST(mes AS date), categoria, SUM(publicaciones), SUM(intercambios), SUM(prestamos)
        FROM (
            SELECT DATE_TRUNC('month', p.fecha_publicacion) AS mes, c.nombre AS categoria,
                   COUNT(*) AS publicaciones, 0 AS intercambios, 0 AS prestamos
            FROM "SwapCloset".prenda p JOIN "SwapCloset".categoria c ON c.id_categoria=p.id_categoria
            WHERE CAST(p.fecha_publicacion AS date) BETWEEN :desde AND :hasta
            GROUP BY 1,2
            UNION ALL
            SELECT DATE_TRUNC('month', s.fecha_creacion), c.nombre, 0,
                   COUNT(DISTINCT s.id_solicitud) FILTER (WHERE LOWER(s.tipo_solicitud)='intercambio'),
                   COUNT(DISTINCT s.id_solicitud) FILTER (WHERE LOWER(s.tipo_solicitud)='prestamo')
            FROM "SwapCloset".solicitud s JOIN "SwapCloset".solicitud_prenda sp ON sp.id_solicitud=s.id_solicitud
            JOIN "SwapCloset".prenda p ON p.id_prenda=sp.id_prenda
            JOIN "SwapCloset".categoria c ON c.id_categoria=p.id_categoria
            WHERE CAST(s.fecha_creacion AS date) BETWEEN :desde AND :hasta
              AND LOWER(s.estado) IN ('aceptada','finalizada','retrasada')
            GROUP BY 1,2
        ) actividad GROUP BY mes,categoria ORDER BY mes,categoria
        """, nativeQuery=true)
    List<Object[]> actividad(@Param("desde") LocalDate desde,@Param("hasta") LocalDate hasta);
}
