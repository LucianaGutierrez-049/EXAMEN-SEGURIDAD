package pe.edu.upeu.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import pe.edu.upeu.dto.CategoriaDTO;

@Path("/categorias")
@RegisterRestClient(configKey = "categoria-api")
public interface CategoriaClient {

    @GET
    @Path("/{id}")
    CategoriaDTO buscarCategoriaPorId(@PathParam("id") Long id);
}
