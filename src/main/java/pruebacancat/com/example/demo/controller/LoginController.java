
package pruebacancat.com.example.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import pruebacancat.com.example.demo.entities.Cliente;
import pruebacancat.com.example.demo.services.ClienteService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class LoginController {

    private final ClienteService clienteService;

    @PostMapping("/login")
    public String iniciarSesion(
            @RequestParam("correo") String correo,
            @RequestParam("contrasena") String contrasena,
            HttpServletRequest request,
            Model model) {

        Cliente cliente = clienteService.autenticar(
                correo, contrasena);

        if (cliente == null) {
            model.addAttribute("error",
                    "Correo o contraseña incorrectos");

            return "login";
        }

        HttpSession session = request.getSession();
        request.changeSessionId();

        session.setAttribute("clienteLogueado", cliente);

        return "redirect:/perfil";
    }

    @PostMapping("/logout")
    public String cerrarSesion(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}
