package pe.edu.upeu.services;

import pe.edu.upeu.entity.Habitacion;
import java.util.List;

public interface HabitacionService {
    Habitacion create(Habitacion habitacion);
    Habitacion update(Long id, Habitacion habitacion);
    void delete(Long id);
    Habitacion findById(Long id);
    List<Habitacion> findAll();
}
