package pe.edu.upeu.config;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.upeu.entity.Categoria;
import pe.edu.upeu.repository.CategoriaRepository;

@ApplicationScoped
public class DataInitializer {

    @Inject
    CategoriaRepository repository;

    @Transactional
    void onStart(@Observes StartupEvent event) {
        if (repository.count() > 0) {
            return;
        }

        repository.persist(crear("Simple", "Habitacion para una persona"));
        repository.persist(crear("Doble", "Habitacion para dos personas"));
        repository.persist(crear("Suite", "Habitacion premium con sala privada"));
    }

    private Categoria crear(String nombre, String descripcion) {
        Categoria categoria = new Categoria();
        categoria.setNombre(nombre);
        categoria.setDescripcion(descripcion);
        categoria.setEstado("A");
        return categoria;
    }
}
