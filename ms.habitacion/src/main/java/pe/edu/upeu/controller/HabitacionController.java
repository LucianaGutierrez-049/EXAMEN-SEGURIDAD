package pe.edu.upeu.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import pe.edu.upeu.entity.Habitacion;
import pe.edu.upeu.services.HabitacionService;

import java.util.List;

@Path("/habitaciones")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class HabitacionController {

    @Inject
    HabitacionService service;

    @GET
    public List<Habitacion> list() {
        return service.findAll();
    }

    @GET
    @Path("/{id}")
    public Habitacion get(@PathParam("id") Long id) {
        return service.findById(id);
    }

    @POST
    public Habitacion create(Habitacion habitacion) {
        return service.create(habitacion);
    }

    @PUT
    @Path("/{id}")
    public Habitacion update(@PathParam("id") Long id, Habitacion habitacion) {
        return service.update(id, habitacion);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.delete(id);
    }
}
