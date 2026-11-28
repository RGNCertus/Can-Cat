package pruebacancat.com.example.demo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import pruebacancat.com.example.demo.entities.Cliente;
import pruebacancat.com.example.demo.services.ClienteService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/clientes")
@RequiredArgsConstructor
public class ClienteRestController {

    private final ClienteService service;

    @GetMapping
    public List<Cliente> selectAll() {
        return service.selectAll();
    }

    @GetMapping("{id}")
    public Cliente selectOne(@PathVariable("id") Integer id) {
        return service.selectOne(id);
    }

    @PostMapping
    public Cliente insert(@RequestBody Cliente cliente) {
        return service.insertUpdate(cliente);
    }
    
    @PutMapping
    public Cliente update(@RequestBody Cliente cliente) {
        return service.insertUpdate(cliente);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable("id") Integer id) {
        service.delete(id);
    }
}