
package pruebacancat.com.example.demo.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lombok.RequiredArgsConstructor;

import pruebacancat.com.example.demo.entities.Cliente;
import pruebacancat.com.example.demo.services.CarritoService;
import pruebacancat.com.example.demo.services.ClienteService;

@Controller
@RequiredArgsConstructor
public class CarritoController {

    private final CarritoService carritoService;
    private final ClienteService clienteService;

    @GetMapping("/carrito")
    public String carrito(HttpSession session, Model model) {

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
        model.addAttribute("carrito",
                carritoService.obtenerCarrito(session));
        model.addAttribute("total",
                carritoService.calcularTotal(session));

        return "carrito";
    }

    @PostMapping("/carrito/agregar")
    public String agregar(
            @RequestParam("idProducto") Integer idProducto,
            @RequestParam(value = "cantidad", defaultValue = "1")
            Integer cantidad,
            HttpSession session,
            RedirectAttributes redirect) {

        if (session.getAttribute("clienteLogueado") == null) {
            return "redirect:/login";
        }

        try {
            carritoService.agregarProducto(
                    idProducto, cantidad, session);

            redirect.addFlashAttribute("mensaje",
                    "Producto agregado correctamente");

        } catch (IllegalArgumentException e) {

            redirect.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/carrito";
    }

    @PostMapping("/carrito/actualizar")
    public String actualizar(
            @RequestParam("idProducto") Integer idProducto,
            @RequestParam("cantidad") Integer cantidad,
            HttpSession session,
            RedirectAttributes redirect) {

        if (session.getAttribute("clienteLogueado") == null) {
            return "redirect:/login";
        }

        try {
            carritoService.actualizarCantidad(
                    idProducto, cantidad, session);

            redirect.addFlashAttribute("mensaje",
                    "Cantidad actualizada correctamente");

        } catch (IllegalArgumentException e) {

            redirect.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/carrito";
    }

    @PostMapping("/carrito/eliminar")
    public String eliminar(
            @RequestParam("idProducto") Integer idProducto,
            HttpSession session,
            RedirectAttributes redirect) {

        if (session.getAttribute("clienteLogueado") == null) {
            return "redirect:/login";
        }

        carritoService.eliminarProducto(idProducto, session);

        redirect.addFlashAttribute("mensaje",
                "Producto eliminado correctamente");

        return "redirect:/carrito";
    }

    @PostMapping("/carrito/vaciar")
    public String vaciar(HttpSession session) {

        if (session.getAttribute("clienteLogueado") == null) {
            return "redirect:/login";
        }

        carritoService.vaciarCarrito(session);

        return "redirect:/carrito";
    }
}
