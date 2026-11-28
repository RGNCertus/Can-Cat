package pruebacancat.com.example.demo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import pruebacancat.com.example.demo.entities.Direccion;
import pruebacancat.com.example.demo.services.DireccionService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/direcciones")
@RequiredArgsConstructor
public class DireccionRestController {

    private final DireccionService service;

    @GetMapping
    public List<Direccion> selectAll() {
        return service.selectAll();
    }

    @GetMapping("{id}")
    public Direccion selectOne(@PathVariable("id") Integer id) {
        return service.selectOne(id);
    }

    @PostMapping
    public Direccion insert(@RequestBody Direccion direccion) {
        return service.insertUpdate(direccion);
    }
    
    @PutMapping
    public Direccion update(@RequestBody Direccion direccion) {
        return service.insertUpdate(direccion);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable("id") Integer id) {
        service.delete(id);
    }
}