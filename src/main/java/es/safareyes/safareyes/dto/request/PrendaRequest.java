package es.safareyes.safareyes.dto.request;

import jakarta.validation.constraints.*;

public record PrendaRequest(
        @NotNull Integer idPerfil,
        @NotNull Integer idCategoria,
        @NotBlank @Size(max = 150) String titulo,
        String descripcion,
        @Size(max = 100) String marca,
        @NotBlank @Size(max = 10) String talla,
        @NotBlank @Size(max = 20) String estado,
        @NotNull Boolean permitePrestamo,
        @NotNull Boolean permiteIntercambio
) {}
