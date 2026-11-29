package es.safareyes.safareyes.mappers;
import es.safareyes.safareyes.modelos.*;
import es.safareyes.safareyes.dto.request.PrendaRequest;
import es.safareyes.safareyes.dto.response.PrendaResponse;
import org.mapstruct.*;
import java.util.List;
@Mapper(componentModel = "spring")
public interface PrendaMapper {
    @Mapping(target="idPerfil", source="perfil.id")
    @Mapping(target="idCategoria", source="categoria.id")
    PrendaResponse convertir(Prenda prenda);
    List<PrendaResponse> convertirLista(List<Prenda> prendas);
    default Integer convertirFoto(Foto foto) { return foto.getId(); }
    @BeanMapping(nullValuePropertyMappingStrategy=NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target="id", ignore=true)
    @Mapping(target="perfil", ignore=true)
    @Mapping(target="categoria", ignore=true)
    @Mapping(target="disponibilidad", ignore=true)
    @Mapping(target="fechaPublicacion", ignore=true)
    @Mapping(target="fotos", ignore=true)
    void actualizar(PrendaRequest request, @MappingTarget Prenda prenda);
}
