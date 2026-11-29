package es.safareyes.safareyes.dto.response;
import java.math.BigDecimal;
import java.util.List;
public record PerfilResponse(Integer id, String username, String nombre,
    String ciudad, String biografia, String tallaCamiseta, String tallaPantalon,
    BigDecimal tallaZapatos, List<String> estilos, double reputacion,
    long totalValoraciones, List<Integer> prendas) {}
