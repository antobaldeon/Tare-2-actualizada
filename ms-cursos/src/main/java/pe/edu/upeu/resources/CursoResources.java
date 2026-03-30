package pe.edu.upeu.resources;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import pe.edu.upeu.dtos.CursoRequest;
import pe.edu.upeu.dtos.CursoResponse;
import pe.edu.upeu.services.CursoService;

import java.net.URI;
import java.util.List;

@Path("/api/cursos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CursoResources {

    private final CursoService cursoService;


    public CursoResources(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GET
    public List<CursoResponse> listar() {
        return cursoService.listar();
    }

    @GET
    @Path("/{id}")
    public CursoResponse obtenerPorId(@PathParam("id") Integer id) {
        return cursoService.obtenerPorId(id);
    }

    @POST
    public Response registrar(@Valid CursoRequest request) {
        CursoResponse response = cursoService.registrar(request);
        return Response.created(URI.create("/api/cursos/" + response.getIdcurso()))
                .entity(response)
                .build();
    }

    @PUT
    @Path("/{id}")
    public CursoResponse actualizar(@PathParam("id") Integer id, @Valid CursoRequest request) {
        return cursoService.actualizar(id, request);
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Integer id) {
        cursoService.eliminar(id);
        return Response.noContent().build();
    }
}
