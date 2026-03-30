package pe.edu.upeu.mapper;

import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.dtos.CursoRequest;
import pe.edu.upeu.dtos.CursoResponse;
import pe.edu.upeu.entity.CursoEntity;

@ApplicationScoped
public class CursoMapper {
    public CursoEntity toEntity(CursoRequest request) {
        CursoEntity entity = new CursoEntity();
        entity.setNombre(request.getNombre());
        entity.setDescripcion(request.getDescripcion());
        return entity;
    }

    public CursoResponse toResponse(CursoEntity entity) {
        return new CursoResponse(
                entity.getIdcurso(),
                entity.getNombre(),
                entity.getDescripcion()
        );
    }

    public void updateEntity(CursoEntity entity, CursoRequest request) {
        entity.setNombre(request.getNombre());
        entity.setDescripcion(request.getDescripcion());
    }
}
