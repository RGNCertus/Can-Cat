package pruebacancat.com.example.demo.controller;

import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import pruebacancat.com.example.demo.entities.Cliente;
import pruebacancat.com.example.demo.services.ClienteService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class RegistroController {

    private final ClienteService clienteService;
    private final MessageSource messageSource;

    @PostMapping("/registro")
    public String registrar(
            @ModelAttribute Cliente cliente,
            @RequestParam("confirmar") String confirmar,
            Model model,
            Locale locale) {

        if (cliente.getNombres() == null ||
            cliente.getNombres().isBlank() ||
            cliente.getApellidos() == null ||
            cliente.getApellidos().isBlank() ||
            cliente.getCorreo() == null ||
            cliente.getCorreo().isBlank() ||
            cliente.getDni() == null ||
            !cliente.getDni().matches("[0-9]{8}")) {

            model.addAttribute("error",
                    messageSource.getMessage(
                            "registro.error.datos", null, locale));

            return "registro";
        }

        if (cliente.getContrasena() == null ||
            cliente.getContrasena().length() < 8) {

            model.addAttribute("error",
                    messageSource.getMessage(
                            "registro.error.longitud", null, locale));

            return "registro";
        }

        if (!cliente.getContrasena().equals(confirmar)) {

            model.addAttribute("error",
                    messageSource.getMessage(
                            "registro.error.coincidencia", null, locale));

            return "registro";
        }

        try {

            clienteService.registrar(cliente);

            return "redirect:/login?registroExitoso=true&lang="
                    + locale.getLanguage();

        } catch (IllegalArgumentException e) {

            String clave = "El correo ya se encuentra registrado"
                    .equals(e.getMessage())
                    ? "registro.error.correo"
                    : "registro.error.general";

            model.addAttribute("error",
                    messageSource.getMessage(clave, null, locale));

            return "registro";
        }
    }
}