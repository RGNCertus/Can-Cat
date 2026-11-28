package pruebacancat.com.example.demo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import pruebacancat.com.example.demo.entities.Pedido;
import pruebacancat.com.example.demo.services.PedidoService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/pedidos")
@RequiredArgsConstructor
public class PedidoRestController {

    private final PedidoService service;

    @GetMapping
    public List<Pedido> selectAll() {
        return service.selectAll();
    }

    @GetMapping("{id}")
    public Pedido selectOne(@PathVariable("id") Integer id) {
        return service.selectOne(id);
    }

    @PostMapping
    public Pedido insert(@RequestBody Pedido pedido) {
        return service.insertUpdate(pedido);
    }
    
    @PutMapping
    public Pedido update(@RequestBody Pedido pedido) {
        return service.insertUpdate(pedido);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable("id") Integer id) {
        service.delete(id);
    }
}