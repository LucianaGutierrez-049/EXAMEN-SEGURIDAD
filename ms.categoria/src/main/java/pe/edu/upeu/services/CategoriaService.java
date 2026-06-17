package pe.edu.upeu.services;

import pe.edu.upeu.entity.Categoria;
import java.util.List;

public interface CategoriaService {
    List<Categoria> findAll();
    Categoria findById(Long id);
}
