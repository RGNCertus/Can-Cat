package pruebacancat.com.example.demo.controller;

import java.util.Locale;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.context.MessageSource;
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
    private final MessageSource messageSource;

    @PostMapping("/login")
    public String iniciarSesion(
            @RequestParam("correo") String correo,
            @RequestParam("contrasena") String contrasena,
            HttpServletRequest request,
            Model model,
            Locale locale) {

        Cliente cliente = clienteService.autenticar(
                correo, contrasena);

        if (cliente == null) {

            model.addAttribute("error",
                    messageSource.getMessage(
                            "login.error", null, locale));

            return "login";
        }

        HttpSession session = request.getSession();
        request.changeSessionId();

        session.setAttribute("clienteLogueado", cliente);

        return "redirect:/perfil?lang=" + locale.getLanguage();
    }

    @PostMapping("/logout")
    public String cerrarSesion(HttpSession session, Locale locale) {

        session.invalidate();

        return "redirect:/login?lang=" + locale.getLanguage();
    }
}