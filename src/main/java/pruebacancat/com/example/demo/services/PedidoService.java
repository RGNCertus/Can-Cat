package pruebacancat.com.example.demo.services;

import java.util.List;
import org.springframework.stereotype.Service;
import pruebacancat.com.example.demo.entities.Pedido;
import pruebacancat.com.example.demo.repositories.PedidoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoService {
    
    private final PedidoRepository repository;

    public List<Pedido> selectAll() {
        return repository.findAll();
    }

    public Pedido selectOne(Integer id) {
        return repository.findById(id).orElse(new Pedido());
    }

    public Pedido insertUpdate(Pedido pedido) {
        return repository.save(pedido);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}