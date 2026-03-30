package pe.edu.upeu.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.entity.CursoEntity;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class CursoRepository implements PanacheRepository<CursoEntity> {
    public List<CursoEntity> listarTodos() {
        return listAll();
    }
    public Optional<CursoEntity> buscarPorId(Integer id) {
        return findByIdOptional(id.longValue());
    }
    public List<CursoEntity> buscarPorNombre(String nombre) {
        return find( "lower(nombre) like lower(?1)", "%" + nombre + "%").list();
    }
}
