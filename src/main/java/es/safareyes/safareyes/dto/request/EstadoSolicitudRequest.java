package es.safareyes.safareyes.dto.request;

import jakarta.validation.constraints.NotBlank;
public record EstadoSolicitudRequest(@NotBlank String estado) {}
