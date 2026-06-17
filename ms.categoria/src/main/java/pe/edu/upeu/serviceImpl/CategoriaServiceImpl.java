package pe.edu.upeu.serviceImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import pe.edu.upeu.entity.Categoria;
import pe.edu.upeu.errors.NotFoundException;
import pe.edu.upeu.repository.CategoriaRepository;
import pe.edu.upeu.services.CategoriaService;

import java.util.List;

@ApplicationScoped
public class CategoriaServiceImpl implements CategoriaService {

    @Inject
    CategoriaRepository repository;

    @Override
    public List<Categoria> findAll() {
        return repository.listAll();
    }

    @Override
    public Categoria findById(Long id) {
        Categoria categoria = repository.findById(id);

        if (categoria == null) {
            throw new NotFoundException("Categoria no encontrada con id: " + id);
        }

        return categoria;
    }
}
