package pe.edu.upeu.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import pe.edu.upeu.entity.Categoria;
import pe.edu.upeu.services.CategoriaService;

import java.util.List;

@Path("/categorias")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoriaController {

    @Inject
    CategoriaService service;

    @GET
    public List<Categoria> list() {
        return service.findAll();
    }

    @GET
    @Path("/{id}")
    public Categoria get(@PathParam("id") Long id) {
        return service.findById(id);
    }
}
