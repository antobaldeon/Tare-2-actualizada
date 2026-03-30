package pe.edu.upeu.services;


import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import pe.edu.upeu.dtos.CursoRequest;
import pe.edu.upeu.dtos.CursoResponse;
import pe.edu.upeu.entity.CursoEntity;
import pe.edu.upeu.errors.CursoNotFoundException;
import pe.edu.upeu.mapper.CursoMapper;
import pe.edu.upeu.repository.CursoRepository;

import java.util.List;

@ApplicationScoped
public class CursoService {

    private final CursoRepository cursoRepository;
    private final CursoMapper cursoMapper;

    public CursoService(CursoRepository cursoRepository, CursoMapper cursoMapper) {
        this.cursoRepository = cursoRepository;
        this.cursoMapper = cursoMapper;
    }

    public List<CursoResponse> listar() {
        return cursoRepository.listarTodos()
                .stream()
                .map(cursoMapper::toResponse)
                .toList();
    }

    public CursoResponse obtenerPorId(Integer id) {
        CursoEntity entity = cursoRepository.buscarPorId(id)
                .orElseThrow(() -> new CursoNotFoundException(id));
        return cursoMapper.toResponse(entity);
    }

    @Transactional
    public CursoResponse registrar(CursoRequest request) {
        CursoEntity entity = cursoMapper.toEntity(request);
        cursoRepository.persist(entity);
        return cursoMapper.toResponse(entity);
    }

    @Transactional
    public CursoResponse actualizar(Integer id, CursoRequest request) {
        CursoEntity entity = cursoRepository.buscarPorId(id)
                .orElseThrow(() -> new CursoNotFoundException(id));
        cursoMapper.updateEntity(entity, request);
        return cursoMapper.toResponse(entity);
    }

    @Transactional
    public void eliminar(Integer id) {
        CursoEntity entity = cursoRepository.buscarPorId(id)
                .orElseThrow(() -> new CursoNotFoundException(id));
        cursoRepository.delete(entity);
    }
}
