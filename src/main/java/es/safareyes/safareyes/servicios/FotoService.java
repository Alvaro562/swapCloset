package es.safareyes.safareyes.servicios;

import es.safareyes.safareyes.dto.response.FotoResponse;
import es.safareyes.safareyes.modelos.*;
import es.safareyes.safareyes.repositorios.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import java.nio.file.*;
import java.io.IOException;
import java.util.UUID;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class FotoService {
    private final iFotoRepository fotoRepository;
    private final iPrendaRepository prendaRepository;
    private final iUsuarioRepository usuarioRepository;

    @Value("${app.storage.dir:storage}")
    private String directorio;

    @Transactional
    public FotoResponse subir(Integer prendaId, Integer usuarioId, MultipartFile archivo) {
        Prenda prenda = prendaRepository.findById(prendaId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        if (!usuario.getIdPerfil().equals(prenda.getPerfil().getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        long cantidad = fotoRepository.countByPrendaId(prendaId);
        if (cantidad >= 5) throw new ResponseStatusException(HttpStatus.CONFLICT, "Maximo cinco fotos");
        if (archivo.isEmpty()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Archivo vacio");
        if (archivo.getSize() > 5 * 1024 * 1024) throw new ResponseStatusException(HttpStatus.PAYLOAD_TOO_LARGE);
        String nombre = archivo.getOriginalFilename() == null ? "" : archivo.getOriginalFilename().toLowerCase(Locale.ROOT);
        String tipo = archivo.getContentType();
        String extension;
        if ("image/jpeg".equals(tipo) && (nombre.endsWith(".jpg") || nombre.endsWith(".jpeg"))) extension = ".jpg";
        else if ("image/png".equals(tipo) && nombre.endsWith(".png")) extension = ".png";
        else if ("image/webp".equals(tipo) && nombre.endsWith(".webp")) extension = ".webp";
        else throw new ResponseStatusException(HttpStatus.UNSUPPORTED_MEDIA_TYPE);
        String fichero = UUID.randomUUID() + extension;
        Path carpeta = Path.of(directorio).toAbsolutePath().normalize();
        Path destino = carpeta.resolve(fichero);
        try {
            Files.createDirectories(carpeta);
            try (var entrada = archivo.getInputStream()) {
                Files.copy(entrada, destino);
            }
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "No se pudo guardar la foto", e);
        }
        Foto foto = new Foto();
        foto.setPrenda(prenda);
        foto.setUrl(fichero);
        foto.setOrden((int) cantidad + 1);
        foto = fotoRepository.save(foto);
        if (cantidad == 0) prenda.setDisponibilidad(true);
        return new FotoResponse(foto.getId(), prendaId, "/api/v1/fotos/" + foto.getId(), foto.getOrden());
    }

    @Transactional(readOnly = true)
    public Resource descargar(Integer id) {
        Foto foto = fotoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        String nombre = foto.getUrl();
        if (nombre == null || !nombre.matches("[0-9a-f-]{36}\\.(jpg|png|webp)")) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        Resource recurso = new FileSystemResource(Path.of(directorio).resolve(nombre));
        if (!recurso.exists() || !recurso.isReadable()) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return recurso;
    }
}
