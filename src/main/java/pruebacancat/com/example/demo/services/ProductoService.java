package pruebacancat.com.example.demo.services;

import java.util.List;
import org.springframework.stereotype.Service;
import pruebacancat.com.example.demo.entities.Producto;
import pruebacancat.com.example.demo.repositories.ProductoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoService {
    
    private final ProductoRepository repository;

    public List<Producto> obtenerDestacados() {
        return repository.findAll(); 
    }

    public Producto selectOne(Integer id) {
        return repository.findById(id).orElse(new Producto());
    }

    public Producto insertUpdate(Producto producto) {
        return repository.save(producto);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }

    public Producto obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public List<Producto> buscarPorNombre(String nombre) {
        return repository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Producto> filtrarProductos(Integer idCategoria, Double precioMax) {
        return repository.filtrarProductos(idCategoria, precioMax);
    }
}