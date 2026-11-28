package pruebacancat.com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pruebacancat.com.example.demo.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}