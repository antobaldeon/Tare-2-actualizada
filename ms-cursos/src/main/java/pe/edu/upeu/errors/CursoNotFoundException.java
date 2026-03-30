    package pe.edu.upeu.errors;

public class CursoNotFoundException extends RuntimeException {
    public CursoNotFoundException(Integer id) {
        super("No existe el producto con id: " + id);

    }
}
