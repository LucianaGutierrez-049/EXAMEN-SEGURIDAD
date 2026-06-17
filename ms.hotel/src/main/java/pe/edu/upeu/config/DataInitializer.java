package pe.edu.upeu.config;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.upeu.entity.Hotel;
import pe.edu.upeu.repository.HotelRepository;

@ApplicationScoped
public class DataInitializer {

    @Inject
    HotelRepository repository;

    @Transactional
    void onStart(@Observes StartupEvent event) {
        if (repository.count() > 0) {
            return;
        }

        repository.persist(new Hotel(null, "Hotel Sol Andino", "Puno", "Av. Lago 123", "A"));
        repository.persist(new Hotel(null, "Hotel Plaza Central", "Cusco", "Plaza Mayor 456", "A"));
    }
}
