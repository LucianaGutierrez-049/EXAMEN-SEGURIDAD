package pe.edu.upeu.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import pe.edu.upeu.entity.Hotel;
import pe.edu.upeu.services.HotelService;

import java.util.List;

@Path("/hoteles")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class HotelController {

    @Inject
    HotelService service;

    @GET
    public List<Hotel> list() {
        return service.findAll();
    }

    @GET
    @Path("/{id}")
    public Hotel get(@PathParam("id") Long id) {
        return service.findById(id);
    }
}
