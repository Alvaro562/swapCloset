package es.safareyes.safareyes.dto.response;
public record AuthResponse(String token, String tipo, long expiresIn, Integer usuarioId, String rol) {}
