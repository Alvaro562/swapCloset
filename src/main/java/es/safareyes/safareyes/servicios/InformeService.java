package es.safareyes.safareyes.servicios;
import es.safareyes.safareyes.dto.response.ActividadCategoriaDto;
import es.safareyes.safareyes.repositorios.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.util.List;
@Service
@RequiredArgsConstructor
public class InformeService {
    private final iInformeRepository informes;
    private final iUsuarioRepository usuarios;
    public List<ActividadCategoriaDto> actividad(Integer usuarioId,LocalDate desde,LocalDate hasta) {
        var usuario=usuarios.findById(usuarioId).orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN));
        if (!"admin".equalsIgnoreCase(usuario.getRol()) && !"moderador".equalsIgnoreCase(usuario.getRol()))
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        if (desde.isAfter(hasta)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Fechas incorrectas");
        return informes.actividad(desde,hasta).stream().map(f -> new ActividadCategoriaDto(f[0].toString(),f[1].toString(),((Number)f[2]).longValue(),((Number)f[3]).longValue(),((Number)f[4]).longValue())).toList();
    }
}
