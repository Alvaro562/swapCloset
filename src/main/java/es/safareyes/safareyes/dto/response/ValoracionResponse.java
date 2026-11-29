package es.safareyes.safareyes.dto.response;
import java.time.*;
public record ValoracionResponse(Integer id, Integer autor, Integer valorado, Integer puntuacion, String comentario) {}
