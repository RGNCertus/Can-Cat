package pruebacancat.com.example.demo.repositories;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import pruebacancat.com.example.demo.entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    Optional<Producto> findFirstByNombreIgnoreCase(String nombre);
}