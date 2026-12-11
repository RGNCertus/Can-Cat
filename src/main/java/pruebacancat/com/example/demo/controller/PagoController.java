
package pruebacancat.com.example.demo.controller;

import java.math.BigDecimal;
import java.util.ArrayList;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lombok.RequiredArgsConstructor;

import pruebacancat.com.example.demo.entities.Cliente;
import pruebacancat.com.example.demo.entities.Pedido;
import pruebacancat.com.example.demo.services.ClienteService;
import pruebacancat.com.example.demo.services.CarritoService;
import pruebacancat.com.example.demo.services.PagoService;

@Controller
@RequiredArgsConstructor
public class PagoController {

    private final ClienteService clienteService;
    private final CarritoService carritoService;
    private final PagoService pagoService;

    @GetMapping("/direccion")
    public String direccion(HttpSession session, Model model) {

        Cliente cliente = (Cliente)
                session.getAttribute("clienteLogueado");

        if (cliente == null) {
            return "redirect:/login";
        }

        if (carritoService.obtenerCarrito(session).isEmpty()) {
            return "redirect:/carrito";
        }

        model.addAttribute("total",
                carritoService.calcularTotal(session));

        return "direccion";
    }

    @PostMapping("/direccion")
    public String guardarDireccion(
            @RequestParam("direccion") String direccion,
            @RequestParam("distrito") String distrito,
            @RequestParam(value = "referencia", defaultValue = "")
            String referencia,
            HttpSession session,
            RedirectAttributes redirect) {

        if (session.getAttribute("clienteLogueado") == null) {
            return "redirect:/login";
        }

        if (carritoService.obtenerCarrito(session).isEmpty()) {
            return "redirect:/carrito";
        }

        if (direccion.isBlank() || distrito.isBlank() ||
            direccion.length() > 255 ||
            distrito.length() > 100 ||
            referencia.length() > 255) {

            redirect.addFlashAttribute("error",
                    "Completa correctamente la dirección");

            return "redirect:/direccion";
        }

        session.setAttribute("direccionCompra", direccion.trim());
        session.setAttribute("distritoCompra", distrito.trim());
        session.setAttribute("referenciaCompra", referencia.trim());

        return "redirect:/confirmacion";
    }

    @GetMapping("/confirmacion")
    public String confirmacion(HttpSession session, Model model) {

        Cliente cliente = (Cliente)
                session.getAttribute("clienteLogueado");

        if (cliente == null) {
            return "redirect:/login";
        }

        if (carritoService.obtenerCarrito(session).isEmpty()) {
            return "redirect:/carrito";
        }

        if (session.getAttribute("direccionCompra") == null) {
            return "redirect:/direccion";
        }

        Cliente actualizado = clienteService.selectOne(
                cliente.getIdCliente());

        if (actualizado == null ||
            actualizado.getIdCliente() == null) {

            session.invalidate();
            return "redirect:/login";
        }

        BigDecimal total = carritoService.calcularTotal(session);

        BigDecimal saldo = BigDecimal.valueOf(
                actualizado.getSaldo());

        model.addAttribute("cliente", actualizado);
        model.addAttribute("carrito",
                carritoService.obtenerCarrito(session));
        model.addAttribute("total", total);
        model.addAttribute("saldoRestante",
                saldo.subtract(total));

        model.addAttribute("saldoSuficiente",
                saldo.compareTo(total) >= 0);

        model.addAttribute("direccion",
                session.getAttribute("direccionCompra"));

        model.addAttribute("distrito",
                session.getAttribute("distritoCompra"));

        model.addAttribute("referencia",
                session.getAttribute("referenciaCompra"));

        return "confirmacion";
    }

    @PostMapping("/pagar")
    public String pagar(
            HttpSession session,
            RedirectAttributes redirect) {

        synchronized (session) {

            Cliente cliente = (Cliente)
                    session.getAttribute("clienteLogueado");

            if (cliente == null) {
                return "redirect:/login";
            }

            if (carritoService.obtenerCarrito(session).isEmpty()) {
                return "redirect:/carrito";
            }

            String direccion = (String)
                    session.getAttribute("direccionCompra");

            String distrito = (String)
                    session.getAttribute("distritoCompra");

            String referencia = (String)
                    session.getAttribute("referenciaCompra");

            if (direccion == null || distrito == null) {
                return "redirect:/direccion";
            }

            try {

                Pedido pedido = pagoService.realizarPago(
                        cliente.getIdCliente(),
                        new ArrayList<>(
                                carritoService.obtenerCarrito(session)),
                        direccion,
                        distrito,
                        referencia);

                carritoService.vaciarCarrito(session);

                session.removeAttribute("direccionCompra");
                session.removeAttribute("distritoCompra");
                session.removeAttribute("referenciaCompra");

                Cliente actualizado = clienteService.selectOne(
                        cliente.getIdCliente());

                session.setAttribute(
                        "clienteLogueado", actualizado);

                redirect.addFlashAttribute(
                        "numeroPedido", pedido.getIdPedido());

                redirect.addFlashAttribute(
                        "totalPagado", pedido.getTotal());

                redirect.addFlashAttribute(
                        "saldoRestante", actualizado.getSaldo());

                return "redirect:/pago-exitoso";

            } catch (IllegalArgumentException e) {

                redirect.addFlashAttribute("error", e.getMessage());

                return "redirect:/confirmacion";
            }
        }
    }

    @GetMapping("/pago-exitoso")
    public String pagoExitoso(
            HttpSession session, Model model) {

        if (session.getAttribute("clienteLogueado") == null) {
            return "redirect:/login";
        }

        if (!model.containsAttribute("numeroPedido")) {
            return "redirect:/perfil";
        }

        return "pago_exitoso";
    }
}
