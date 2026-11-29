package es.safareyes.safareyes.servicios;

import es.safareyes.safareyes.dto.request.PrendaRequest;
import es.safareyes.safareyes.dto.response.PrendaResponse;
import es.safareyes.safareyes.modelos.*;
import es.safareyes.safareyes.repositorios.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PrendaService {

    private final iUsuarioRepository usuarios;
    private final iPrendaRepository prendaRepository;
    private final iPerfilRepository perfilRepository;
    private final iCategoriaRepository categoriaRepository;

    public Page<PrendaResponse> listar(Integer categoria, String talla,
            String estado, String ciudad, Boolean prestamo,
            Boolean intercambio, Pageable pageable) {

        Specification<Prenda> filtro = (root, query, cb) ->
                cb.and(cb.isTrue(root.get("disponibilidad")),
                        cb.isNotEmpty(root.get("fotos")));

        if (categoria != null) {
            filtro = filtro.and((root, query, cb) ->
                    cb.equal(root.get("categoria").get("id"), categoria));
        }
        if (talla != null) {
            filtro = filtro.and((root, query, cb) ->
                    cb.equal(root.get("talla"), talla));
        }
        if (estado != null) {
            filtro = filtro.and((root, query, cb) ->
                    cb.equal(root.get("estado"), estado));
        }
        if (ciudad != null) {
            filtro = filtro.and((root, query, cb) ->
                    cb.equal(root.get("perfil").get("ciudad"), ciudad));
        }
        if (prestamo != null) {
            filtro = filtro.and((root, query, cb) ->
                    cb.equal(root.get("permitePrestamo"), prestamo));
        }
        if (intercambio != null) {
            filtro = filtro.and((root, query, cb) ->
                    cb.equal(root.get("permiteIntercambio"), intercambio));
        }
        return prendaRepository.findAll(filtro, pageable)
                .map(this::convertirResponse);
    }

    public PrendaResponse buscar(Integer id) {
        Prenda prenda = obtener(id);
        if (!Boolean.TRUE.equals(prenda.getDisponibilidad()) ||
                prenda.getFotos() == null || prenda.getFotos().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return convertirResponse(prenda);
    }

    @Transactional
    public PrendaResponse crear(PrendaRequest request, Integer usuarioId) {
        Prenda prenda = new Prenda();
        prenda.setPerfil(perfilRepository.findById(perfilActual(usuarioId))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)));
        actualizarDatos(prenda, request);
        prenda.setDisponibilidad(false);
        prenda.setFechaPublicacion(LocalDateTime.now());
        return convertirResponse(prendaRepository.save(prenda));
    }

    @Transactional
    public PrendaResponse modificar(Integer id, PrendaRequest request, Integer usuarioId) {
        Prenda prenda = obtener(id);
        if (!prenda.getPerfil().getId().equals(perfilActual(usuarioId))) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        actualizarDatos(prenda, request);
        return convertirResponse(prendaRepository.save(prenda));
    }

    @Transactional
    public void retirar(Integer id, Integer usuarioId, boolean moderador) {
        Prenda prenda = obtener(id);
        if (!moderador && !prenda.getPerfil().getId().equals(perfilActual(usuarioId))) throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        prenda.setDisponibilidad(false);
        prendaRepository.save(prenda);
    }

    private Integer perfilActual(Integer id) { return usuarios.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED)).getIdPerfil(); }

    private Prenda obtener(Integer id) {
        return prendaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    private void actualizarDatos(Prenda prenda, PrendaRequest request) {
        if (!request.permitePrestamo() && !request.permiteIntercambio()) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,
                    "Selecciona al menos una modalidad");
        }
        prenda.setCategoria(categoriaRepository.findById(request.idCategoria())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)));
        prenda.setTitulo(request.titulo());
        prenda.setDescripcion(request.descripcion());
        prenda.setMarca(request.marca());
        prenda.setTalla(request.talla());
        prenda.setEstado(request.estado());
        prenda.setPermitePrestamo(request.permitePrestamo());
        prenda.setPermiteIntercambio(request.permiteIntercambio());
    }

    private PrendaResponse convertirResponse(Prenda prenda) {
        List<Integer> fotos = prenda.getFotos() == null ? List.of() :
                prenda.getFotos().stream().map(Foto::getId).toList();
        return new PrendaResponse(prenda.getId(), prenda.getPerfil().getId(),
                prenda.getCategoria().getId(), prenda.getTitulo(),
                prenda.getDescripcion(), prenda.getMarca(), prenda.getTalla(),
                prenda.getEstado(), prenda.getDisponibilidad(),
                prenda.getPermitePrestamo(), prenda.getPermiteIntercambio(),
                prenda.getFechaPublicacion(), fotos);
    }
}
