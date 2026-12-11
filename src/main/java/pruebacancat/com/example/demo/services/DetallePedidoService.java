package pruebacancat.com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import pruebacancat.com.example.demo.entities.DetallePedido;
import pruebacancat.com.example.demo.repositories.DetallePedidoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DetallePedidoService {

    private final DetallePedidoRepository repository;

    public List<DetallePedido> selectAll() {
        return repository.findAll();
    }

    public DetallePedido selectOne(Integer id) {
        return repository.findById(id).orElse(new DetallePedido());
    }

    public DetallePedido insertUpdate(DetallePedido detalle) {
        return repository.save(detalle);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }

    public List<DetallePedido> obtenerDetallesPedido(Integer idPedido) {

        return repository.findByPedido_IdPedidoOrderByIdDetalleAsc(
                idPedido);
    }
}