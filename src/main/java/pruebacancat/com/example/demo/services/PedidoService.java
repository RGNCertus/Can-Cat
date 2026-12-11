package pruebacancat.com.example.demo.services;

import java.util.List;
import java.util.Optional;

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

    public List<Pedido> obtenerPedidosCliente(Integer idCliente) {

        return repository.findByCliente_IdClienteOrderByFechaDesc(
                idCliente);
    }

    public Optional<Pedido> obtenerPedidoCliente(
            Integer idPedido, Integer idCliente) {

        return repository.findByIdPedidoAndCliente_IdCliente(
                idPedido, idCliente);
    }
}