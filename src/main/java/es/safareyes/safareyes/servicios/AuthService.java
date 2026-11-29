package es.safareyes.safareyes.servicios;
import es.safareyes.safareyes.modelos.*;
import es.safareyes.safareyes.repositorios.*;
import es.safareyes.safareyes.dto.request.*;
import es.safareyes.safareyes.dto.response.AuthResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.time.*;
import java.util.*;
@Service
@RequiredArgsConstructor
public class AuthService {
    private final iUsuarioRepository usuarios;
    private final iPerfilRepository perfiles;
    private final PasswordEncoder encoder;
    private final JwtEncoder jwt;
    public AuthResponse login(LoginRequest r) {
        Usuario u = usuarios.findByUsernameIgnoreCase(r.username()).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Credenciales incorrectas"));
        if (!encoder.matches(r.contrasena(),u.getContrasena())) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Credenciales incorrectas");
        return token(u);
    }
    @Transactional
    public AuthResponse registro(RegistroRequest r) {
        if (r.fechaNacimiento().isAfter(LocalDate.now().minusYears(16))) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Edad minima: 16");
        if (r.contrasena().getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Contrasena demasiado larga");
        if (usuarios.findByUsernameIgnoreCase(r.username()).isPresent() || perfiles.existsByEmailIgnoreCase(r.email())) throw new ResponseStatusException(HttpStatus.CONFLICT,"Usuario o email existente");
        Perfil p = new Perfil(); p.setNombre(r.nombre()); p.setApellido1(r.apellido1()); p.setEmail(r.email()); p.setFechaNacimiento(r.fechaNacimiento());
        p = perfiles.save(p);
        Usuario u = new Usuario(); u.setIdPerfil(p.getId()); u.setUsername(r.username()); u.setContrasena(encoder.encode(r.contrasena())); u.setRol("usuario");
        return token(usuarios.save(u));
    }
    private AuthResponse token(Usuario u) {
        Instant ahora = Instant.now(); String rol = u.getRol().toUpperCase(Locale.ROOT);
        var claims = JwtClaimsSet.builder().subject(u.getId().toString()).issuedAt(ahora).expiresAt(ahora.plusSeconds(3600)).claim("roles",List.of(rol)).build();
        String token = jwt.encode(JwtEncoderParameters.from(JwsHeader.with(MacAlgorithm.HS256).build(),claims)).getTokenValue();
        return new AuthResponse(token,"Bearer",3600,u.getId(),rol);
    }
}
