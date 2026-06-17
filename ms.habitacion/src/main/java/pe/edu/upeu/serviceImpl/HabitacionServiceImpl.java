package pe.edu.upeu.serviceImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.faulttolerance.CircuitBreaker;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Timeout;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import pe.edu.upeu.client.CategoriaClient;
import pe.edu.upeu.client.HotelClient;
import pe.edu.upeu.dto.CategoriaDTO;
import pe.edu.upeu.dto.HotelDTO;
import pe.edu.upeu.entity.Habitacion;
import pe.edu.upeu.errors.BadRequestException;
import pe.edu.upeu.errors.ConflictException;
import pe.edu.upeu.errors.NotFoundException;
import pe.edu.upeu.repository.HabitacionRepository;
import pe.edu.upeu.services.HabitacionService;

import java.util.List;

@ApplicationScoped
public class HabitacionServiceImpl implements HabitacionService {

    @Inject
    HabitacionRepository repository;

    @Inject
    @RestClient
    HotelClient hotelClient;

    @Inject
    @RestClient
    CategoriaClient categoriaClient;

    @CircuitBreaker(requestVolumeThreshold = 4, failureRatio = 0.5, delay = 5000)
    @Fallback(fallbackMethod = "fallbackHotel")
    @Timeout(3000)
    public HotelDTO obtenerHotel(Long id) {
        return hotelClient.buscarHotelPorId(id);
    }

    public HotelDTO fallbackHotel(Long id) {
        HotelDTO hotel = new HotelDTO();
        hotel.idhotel = id;
        hotel.estado = "I";
        return hotel;
    }

    @CircuitBreaker(requestVolumeThreshold = 4, failureRatio = 0.5, delay = 5000)
    @Fallback(fallbackMethod = "fallbackCategoria")
    @Timeout(3000)
    public CategoriaDTO obtenerCategoria(Long id) {
        return categoriaClient.buscarCategoriaPorId(id);
    }

    public CategoriaDTO fallbackCategoria(Long id) {
        CategoriaDTO categoria = new CategoriaDTO();
        categoria.idcategoria = id;
        categoria.estado = "I";
        return categoria;
    }

    @Override
    @Transactional
    public Habitacion create(Habitacion habitacion) {
        validarHabitacion(habitacion);

        if (repository.find("idhotel = ?1 and numero = ?2", habitacion.getIdhotel(), habitacion.getNumero()).firstResult() != null) {
            throw new ConflictException("Ya existe una habitacion con ese numero en el hotel indicado");
        }

        repository.persist(habitacion);
        return habitacion;
    }

    @Override
    @Transactional
    public Habitacion update(Long id, Habitacion habitacion) {
        Habitacion entity = repository.findById(id);

        if (entity == null) {
            throw new NotFoundException("Habitacion no encontrada con id: " + id);
        }

        validarHabitacion(habitacion);

        Habitacion duplicada = repository.find("idhotel = ?1 and numero = ?2", habitacion.getIdhotel(), habitacion.getNumero()).firstResult();
        if (duplicada != null && !duplicada.getIdhabitacion().equals(id)) {
            throw new ConflictException("Ya existe una habitacion con ese numero en el hotel indicado");
        }

        entity.setIdhotel(habitacion.getIdhotel());
        entity.setIdcategoria(habitacion.getIdcategoria());
        entity.setNumero(habitacion.getNumero());
        entity.setPiso(habitacion.getPiso());
        entity.setCapacidad(habitacion.getCapacidad());
        entity.setPrecioNoche(habitacion.getPrecioNoche());
        entity.setEstado(habitacion.getEstado());

        return entity;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new NotFoundException("Habitacion no encontrada con id: " + id);
        }
    }

    @Override
    public Habitacion findById(Long id) {
        Habitacion habitacion = repository.findById(id);

        if (habitacion == null) {
            throw new NotFoundException("Habitacion no encontrada con id: " + id);
        }

        return habitacion;
    }

    @Override
    public List<Habitacion> findAll() {
        return repository.listAll();
    }

    private void validarHabitacion(Habitacion habitacion) {
        if (habitacion.getIdhotel() == null) {
            throw new BadRequestException("El hotel es obligatorio");
        }

        if (habitacion.getIdcategoria() == null) {
            throw new BadRequestException("La categoria es obligatoria");
        }

        if (habitacion.getNumero() == null || habitacion.getNumero().isBlank()) {
            throw new BadRequestException("El numero de habitacion es obligatorio");
        }

        if (habitacion.getCapacidad() == null || habitacion.getCapacidad() <= 0) {
            throw new BadRequestException("La capacidad debe ser mayor a 0");
        }

        if (habitacion.getPrecioNoche() == null || habitacion.getPrecioNoche() <= 0) {
            throw new BadRequestException("El precio por noche debe ser mayor a 0");
        }

        HotelDTO hotel = obtenerHotel(habitacion.getIdhotel());
        if (hotel == null || !"A".equals(hotel.estado)) {
            throw new BadRequestException("Hotel inactivo, inexistente o servicio no disponible");
        }

        CategoriaDTO categoria = obtenerCategoria(habitacion.getIdcategoria());
        if (categoria == null || !"A".equals(categoria.estado)) {
            throw new BadRequestException("Categoria inactiva, inexistente o servicio no disponible");
        }
    }
}
