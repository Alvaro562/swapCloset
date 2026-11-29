package es.safareyes.safareyes.dto.response;

import java.time.LocalDate;
import java.util.List;
public record SolicitudResponse(Integer id, Integer idSolicitante, String tipoSolicitud,
    String estado, LocalDate fechaInicio, LocalDate fechaFin, List<Integer> prendas) {}
