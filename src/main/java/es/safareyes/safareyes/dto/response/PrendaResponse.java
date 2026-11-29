package es.safareyes.safareyes.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public record PrendaResponse(
        Integer id,
        Integer idPerfil,
        Integer idCategoria,
        String titulo,
        String descripcion,
        String marca,
        String talla,
        String estado,
        Boolean disponibilidad,
        Boolean permitePrestamo,
        Boolean permiteIntercambio,
        LocalDateTime fechaPublicacion,
        List<Integer> fotos
) {}
