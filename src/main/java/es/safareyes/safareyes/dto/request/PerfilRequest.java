package es.safareyes.safareyes.dto.request;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;
public record PerfilRequest(
    @NotBlank @Size(max=100) String ciudad,
    String biografia,
    @NotBlank @Pattern(regexp="XS|S|M|L|XL|XXL") String tallaCamiseta,
    @NotBlank @Pattern(regexp="3[4-9]|4[0-9]|50") String tallaPantalon,
    @NotNull @DecimalMin("35") @DecimalMax("46") BigDecimal tallaZapatos,
    @NotNull @Size(min=1,max=5) List<@NotNull Integer> estilos
) {}
