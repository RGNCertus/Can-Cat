
package pruebacancat.com.example.demo.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import pruebacancat.com.example.demo.entities.Cliente;
import pruebacancat.com.example.demo.entities.Producto;
import pruebacancat.com.example.demo.services.ClienteService;
import pruebacancat.com.example.demo.services.ProductoService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class NavegacionController {

    private final ProductoService productoService;
    private final ClienteService clienteService;

    @GetMapping("/catalogo")
    public String catalogo(
            @RequestParam(name = "buscar", required = false)
            String buscar,
            Model model) {

        List<Producto> productos;

        if (buscar != null && !buscar.isEmpty()) {

            productos = productoService.buscarPorNombre(buscar);
            model.addAttribute("textoBusqueda", buscar);

        } else {

            productos = productoService.obtenerDestacados();
        }

        model.addAttribute("listaProductos", productos);

        return "catalogo";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/registro")
    public String registro() {
        return "registro";
    }

    @GetMapping("/mis_pedidos")
    public String misPedidos() {
        return "mis_pedidos";
    }

    @GetMapping("/perfil")
    public String perfil(HttpSession session, Model model) {

        Cliente cliente = (Cliente)
                session.getAttribute("clienteLogueado");

        if (cliente == null) {
            return "redirect:/login";
        }

        Cliente actualizado = clienteService.selectOne(
                cliente.getIdCliente());

        if (actualizado == null ||
            actualizado.getIdCliente() == null) {

            session.invalidate();

            return "redirect:/login";
        }

        session.setAttribute("clienteLogueado", actualizado);

        model.addAttribute("cliente", actualizado);

        return "perfil";
    }

    @GetMapping("/producto/detalle/{id}")
    public String detalleProducto(
            @PathVariable("id") Integer id,
            Model model) {

        Producto producto = productoService.obtenerPorId(id);

        if (producto != null) {

            model.addAttribute("producto", producto);

            return "detalle_producto";
        } else {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado");
        }
      
}
