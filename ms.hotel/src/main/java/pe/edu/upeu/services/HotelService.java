package pe.edu.upeu.services;

import pe.edu.upeu.entity.Hotel;
import java.util.List;

public interface HotelService {
    List<Hotel> findAll();
    Hotel findById(Long id);
}
