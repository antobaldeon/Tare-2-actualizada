package pe.edu.upeu.dtos;

import java.time.LocalDate;

public class CursoResponse {

    private Integer idcurso;
    private String nombre;
    private String descripcion;


    public CursoResponse() {
    }

    public CursoResponse(Integer idcurso, String nombre, String descripcion) {
        this.idcurso = idcurso;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public Integer getIdcurso() {
        return idcurso;
    }

    public void setIdcurso(Integer idcurso) {
        this.idcurso = idcurso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
