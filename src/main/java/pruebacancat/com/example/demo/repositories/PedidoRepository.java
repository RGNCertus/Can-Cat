package pruebacancat.com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pruebacancat.com.example.demo.entities.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}