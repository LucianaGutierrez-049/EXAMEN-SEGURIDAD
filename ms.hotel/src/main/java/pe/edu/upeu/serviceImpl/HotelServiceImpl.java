package pe.edu.upeu.serviceImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import pe.edu.upeu.entity.Hotel;
import pe.edu.upeu.errors.NotFoundException;
import pe.edu.upeu.repository.HotelRepository;
import pe.edu.upeu.services.HotelService;

import java.util.List;

@ApplicationScoped
public class HotelServiceImpl implements HotelService {

    @Inject
    HotelRepository repository;

    @Override
    public List<Hotel> findAll() {
        return repository.listAll();
    }

    @Override
    public Hotel findById(Long id) {
        Hotel hotel = repository.findById(id);

        if (hotel == null) {
            throw new NotFoundException("Hotel no encontrado con id: " + id);
        }

        return hotel;
    }
}
