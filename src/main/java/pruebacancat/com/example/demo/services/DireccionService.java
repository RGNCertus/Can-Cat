package pruebacancat.com.example.demo.services;

import java.util.List;
import org.springframework.stereotype.Service;
import pruebacancat.com.example.demo.entities.Direccion;
import pruebacancat.com.example.demo.repositories.DireccionRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DireccionService {
    
    private final DireccionRepository repository;

    public List<Direccion> selectAll() {
        return repository.findAll();
    }

    public Direccion selectOne(Integer id) {
        return repository.findById(id).orElse(new Direccion());
    }

    public Direccion insertUpdate(Direccion direccion) {
        return repository.save(direccion);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}