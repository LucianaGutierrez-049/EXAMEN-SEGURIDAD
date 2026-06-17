package pe.edu.upeu.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import pe.edu.upeu.dto.HotelDTO;

@Path("/hoteles")
@RegisterRestClient(configKey = "hotel-api")
public interface HotelClient {

    @GET
    @Path("/{id}")
    HotelDTO buscarHotelPorId(@PathParam("id") Long id);
}
