
package pruebacancat.com.example.demo.controller;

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

    @PostMapping("/registro")
    public String registrar(
            @ModelAttribute Cliente cliente,
            @RequestParam("confirmar") String confirmar,
            Model model) {

        if (cliente.getNombres() == null ||
            cliente.getNombres().isBlank() ||
            cliente.getApellidos() == null ||
            cliente.getApellidos().isBlank() ||
            cliente.getCorreo() == null ||
            cliente.getCorreo().isBlank() ||
            cliente.getDni() == null ||
            !cliente.getDni().matches("[0-9]{8}")) {

            model.addAttribute("error",
                    "Completa correctamente tus datos");
            return "registro";
        }

        if (cliente.getContrasena() == null ||
            cliente.getContrasena().length() < 8) {

            model.addAttribute("error",
                    "La contraseña debe tener al menos 8 caracteres");
            return "registro";
        }

        if (!cliente.getContrasena().equals(confirmar)) {

            model.addAttribute("error",
                    "Las contraseñas no coinciden");
            return "registro";
        }

        try {
            clienteService.registrar(cliente);
            return "redirect:/login?registroExitoso";

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());
            return "registro";
        }
    }
}

