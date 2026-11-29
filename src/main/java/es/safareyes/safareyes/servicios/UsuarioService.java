package es.safareyes.safareyes.servicios;
import es.safareyes.safareyes.modelos.*;
import es.safareyes.safareyes.repositorios.*;
import es.safareyes.safareyes.dto.request.PerfilRequest;
import es.safareyes.safareyes.dto.response.PerfilResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.HashSet;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UsuarioService {
    private final iUsuarioRepository usuarios;
    private final iPerfilRepository perfiles;
    private final iPerfilEstiloRepository perfilEstilos;
    private final iEstiloRepository estilos;
    private final iValoracionRepository valoraciones;
    private final iPrendaRepository prendas;

    private Usuario usuario(Integer id) {
        return usuarios.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    private Perfil perfil(Usuario u) {
        return perfiles.findById(u.getIdPerfil()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    public PerfilResponse buscar(Integer id) {
        Usuario u = usuario(id);
        Perfil p = perfil(u);
        Double media = valoraciones.media(p.getId());
        return new PerfilResponse(u.getId(), u.getUsername(), p.getNombre(), p.getCiudad(), p.getBiografia(),
            p.getTallaCamiseta(), p.getTallaPantalon(), p.getTallaZapatos(),
            perfilEstilos.findByIdIdPerfil(p.getId()).stream().map(e -> e.getEstilo().getNombre()).toList(),
            media == null ? 0 : Math.round(media * 10) / 10.0,
            valoraciones.countByValoradoId(p.getId()),
            prendas.findByPerfilId(p.getId()).stream().filter(pr -> Boolean.TRUE.equals(pr.getDisponibilidad())).map(Prenda::getId).toList());
    }
    public List<PerfilResponse> afines(Integer id) {
        return perfilEstilos.buscarAfines(usuario(id).getIdPerfil()).stream().map(this::buscar).toList();
    }
    @Transactional
    public PerfilResponse modificar(Integer id, PerfilRequest request) {
        Perfil p = perfil(usuario(id));
        if (new HashSet<>(request.estilos()).size() != request.estilos().size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Estilos repetidos");
        }
        List<Estilo> seleccion = estilos.findAllById(request.estilos());
        if (seleccion.size() != request.estilos().size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Estilo inexistente");
        }
        p.setCiudad(request.ciudad());
        p.setBiografia(request.biografia());
        p.setTallaCamiseta(request.tallaCamiseta());
        p.setTallaPantalon(request.tallaPantalon());
        p.setTallaZapatos(request.tallaZapatos());
        perfiles.save(p);
        for (PerfilEstilo pe : perfilEstilos.findByIdIdPerfil(p.getId())) {
            if (!request.estilos().contains(pe.getEstilo().getId())) perfilEstilos.delete(pe);
        }
        for (Estilo e : seleccion) {
            if (!perfilEstilos.existsByIdIdPerfilAndIdIdEstilo(p.getId(), e.getId())) {
                perfilEstilos.save(new PerfilEstilo(new PerfilEstiloId(p.getId(), e.getId()), p, e));
            }
        }
        return buscar(id);
    }
}
