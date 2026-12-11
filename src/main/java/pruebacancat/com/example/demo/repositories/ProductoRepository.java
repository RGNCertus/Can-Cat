package pruebacancat.com.example.demo.repositories;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pruebacancat.com.example.demo.entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    Optional<Producto> findFirstByNombreIgnoreCase(String nombre);

    @Query("SELECT p FROM Producto p WHERE " +
        "(:idCategoria IS NULL OR p.categoria.idCategoria = :idCategoria) AND " +
        "(:precioMax IS NULL OR p.precio <= :precioMax)")
    List<Producto> filtrarProductos(@Param("idCategoria") Integer idCategoria, @Param("precioMax") Double precioMax);
}