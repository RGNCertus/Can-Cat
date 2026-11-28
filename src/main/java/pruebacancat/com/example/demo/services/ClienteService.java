package pruebacancat.com.example.demo.services;

import java.util.List;
import org.springframework.stereotype.Service;
import pruebacancat.com.example.demo.entities.Cliente;
import pruebacancat.com.example.demo.repositories.ClienteRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteService {
    
    private final ClienteRepository repository;

    public List<Cliente> selectAll() {
        return repository.findAll();
    }

    public Cliente selectOne(Integer id) {
        return repository.findById(id).orElse(new Cliente());
    }

    public Cliente insertUpdate(Cliente cliente) {
        return repository.save(cliente);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}