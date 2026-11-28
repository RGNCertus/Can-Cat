package pruebacancat.com.example.demo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import pruebacancat.com.example.demo.entities.Producto;
import pruebacancat.com.example.demo.services.ProductoService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/productos")
@RequiredArgsConstructor
public class ProductoRestController {

    private final ProductoService service;

    @GetMapping
    public List<Producto> selectAll() {
        return service.obtenerDestacados();
    }

    @GetMapping("{id}")
    public Producto selectOne(@PathVariable("id") Integer id) {
        return service.selectOne(id);
    }

    @PostMapping
    public Producto insert(@RequestBody Producto producto) {
        return service.insertUpdate(producto);
    }
    
    @PutMapping
    public Producto update(@RequestBody Producto producto) {
        return service.insertUpdate(producto);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable("id") Integer id) {
        service.delete(id);
    }
}