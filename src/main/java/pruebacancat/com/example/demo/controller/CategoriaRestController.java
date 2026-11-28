package pruebacancat.com.example.demo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import pruebacancat.com.example.demo.entities.Categoria;
import pruebacancat.com.example.demo.services.CategoriaService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/categorias")
@RequiredArgsConstructor
public class CategoriaRestController {

    private final CategoriaService service;

    @GetMapping
    public List<Categoria> selectAll() {
        return service.selectAll();
    }

    @GetMapping("{id}")
    public Categoria selectOne(@PathVariable("id") Integer id) {
        return service.selectOne(id);
    }

    @PostMapping
    public Categoria insert(@RequestBody Categoria categoria) {
        return service.insertUpdate(categoria);
    }
    
    @PutMapping
    public Categoria update(@RequestBody Categoria categoria) {
        return service.insertUpdate(categoria);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable("id") Integer id) {
        service.delete(id);
    }
}