package pruebacancat.com.example.demo.services;

import java.util.List;
import org.springframework.stereotype.Service;
import pruebacancat.com.example.demo.entities.Categoria;
import pruebacancat.com.example.demo.repositories.CategoriaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    
    private final CategoriaRepository repository;

    public List<Categoria> selectAll() {
        return repository.findAll();
    }

    public Categoria selectOne(Integer id) {
        return repository.findById(id).orElse(new Categoria());
    }

    public Categoria insertUpdate(Categoria categoria) {
        return repository.save(categoria);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}