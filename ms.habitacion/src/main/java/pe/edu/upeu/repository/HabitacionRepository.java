package pe.edu.upeu.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.entity.Habitacion;

@ApplicationScoped
public class HabitacionRepository implements PanacheRepository<Habitacion> {
}
