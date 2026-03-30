package pe.edu.upeu.mapper;

import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.dtos.AlumnoRequest;
import pe.edu.upeu.dtos.AlumnoResponse;
import pe.edu.upeu.entity.AlumnoEntity;

@ApplicationScoped
public class AlumnoMapper {
    public AlumnoEntity toEntity(AlumnoRequest request) {
        AlumnoEntity entity = new AlumnoEntity();
        entity.setDni(request.getDni());
        entity.setApellidos(request.getApellidos());
        entity.setNombres(request.getNombres());
        entity.setFechaNac(request.getFechaNac());
        entity.setDireccion(request.getDireccion());
        entity.setTelefono(request.getTelefono());
        entity.setCorreo(request.getCorreo());
        entity.setCursoId(request.getCursoId());
        return entity;
    }

    public AlumnoResponse toResponse(AlumnoEntity entity) {
        return new AlumnoResponse(
                entity.getIdalumno(),
                entity.getDni(),
                entity.getApellidos(),
                entity.getNombres(),
                entity.getFechaNac(),
                entity.getCursoId()
                );
    }

    public void updateEntity(AlumnoEntity entity, AlumnoRequest request) {
        entity.setDni(request.getDni());
        entity.setApellidos(request.getApellidos());
        entity.setNombres(request.getNombres());
        entity.setFechaNac(request.getFechaNac());
        entity.setDireccion(request.getDireccion());
        entity.setTelefono(request.getTelefono());
        entity.setCorreo(request.getCorreo());
        entity.setCursoId(request.getCursoId());
    }
}
