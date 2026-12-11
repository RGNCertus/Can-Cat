package pruebacancat.com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pruebacancat.com.example.demo.entities.DetallePedido;

public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Integer> {

    List<DetallePedido> findByPedido_IdPedidoOrderByIdDetalleAsc(
            Integer idPedido);
}