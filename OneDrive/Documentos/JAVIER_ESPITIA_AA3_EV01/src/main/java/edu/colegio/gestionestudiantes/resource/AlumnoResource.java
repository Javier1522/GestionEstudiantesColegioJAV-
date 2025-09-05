package edu.colegio.gestionestudiantes.resource;

import edu.colegio.gestionestudiantes.dto.ApiError;
import edu.colegio.gestionestudiantes.model.Alumno;
import edu.colegio.gestionestudiantes.service.AlumnoService;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import java.sql.SQLException;
import java.util.List;

/**
 * Recurso REST para exponer el módulo "Alumnos".
 * Endpoints: CRUD básicos para probar con Postman.
 */
@Path("/alumnos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AlumnoResource {

    private final AlumnoService service = new AlumnoService();

    @GET
    public List<Alumno> listar() throws SQLException {
        return service.listar();
    }

    @GET
    @Path("{id}")
    public Response porId(@PathParam("id") long id) throws SQLException {
        return service.porId(id)
            .map(a -> Response.ok(a).build())
            .orElseGet(() -> Response.status(Response.Status.NOT_FOUND)
                .entity(new ApiError("Alumno no encontrado", "ID: " + id, 404)).build());
    }

    @POST
    public Response crear(@Valid Alumno a) throws SQLException {
        Alumno creado = service.crear(a);
        return Response.created(URI.create("/api/alumnos/" + creado.getId()))
                .entity(creado)
                .build();
    }

    @PUT
    @Path("{id}")
    public Response actualizar(@PathParam("id") long id, @Valid Alumno a) throws SQLException {
        boolean ok = service.actualizar(id, a);
        if (!ok) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ApiError("No existe el alumno a actualizar", "ID: " + id, 404))
                    .build();
        }
        return Response.ok(service.porId(id).orElse(a)).build();
    }

    @DELETE
    @Path("{id}")
    public Response eliminar(@PathParam("id") long id) throws SQLException {
        boolean ok = service.eliminar(id);
        if (!ok) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ApiError("No existe el alumno a eliminar", "ID: " + id, 404))
                    .build();
        }
        return Response.noContent().build();
    }

    @GET
    @Path("salud")
    public Response salud() {
        return Response.ok("{"status":"ok"}").build();
    }
}
