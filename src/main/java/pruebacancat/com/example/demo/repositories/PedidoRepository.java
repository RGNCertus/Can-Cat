package pruebacancat.com.example.demo.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import pruebacancat.com.example.demo.entities.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    List<Pedido> findByCliente_IdClienteOrderByFechaDesc(Integer idCliente);

    Optional<Pedido> findByIdPedidoAndCliente_IdCliente(
            Integer idPedido, Integer idCliente);
}