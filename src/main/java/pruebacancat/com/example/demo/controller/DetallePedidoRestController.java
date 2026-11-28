package pruebacancat.com.example.demo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import pruebacancat.com.example.demo.entities.DetallePedido;
import pruebacancat.com.example.demo.services.DetallePedidoService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/detalles")
@RequiredArgsConstructor
public class DetallePedidoRestController {

    private final DetallePedidoService service;

    @GetMapping
    public List<DetallePedido> selectAll() {
        return service.selectAll();
    }

    @GetMapping("{id}")
    public DetallePedido selectOne(@PathVariable("id") Integer id) {
        return service.selectOne(id);
    }

    @PostMapping
    public DetallePedido insert(@RequestBody DetallePedido detalle) {
        return service.insertUpdate(detalle);
    }
    
    @PutMapping
    public DetallePedido update(@RequestBody DetallePedido detalle) {
        return service.insertUpdate(detalle);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable("id") Integer id) {
        service.delete(id);
    }
}