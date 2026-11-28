package pruebacancat.com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pruebacancat.com.example.demo.entities.Direccion;

public interface DireccionRepository extends JpaRepository<Direccion, Integer> {
}