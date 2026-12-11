
package pruebacancat.com.example.demo.services;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import pruebacancat.com.example.demo.entities.Cliente;
import pruebacancat.com.example.demo.repositories.ClienteRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;

    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public List<Cliente> selectAll() {
        return repository.findAll();
    }

    public Cliente selectOne(Integer id) {
        return repository.findById(id).orElse(new Cliente());
    }

    public Cliente insertUpdate(Cliente cliente) {
        return repository.save(cliente);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }

    public Cliente registrar(Cliente cliente) {

        if (repository.existsByCorreo(cliente.getCorreo())) {
            throw new IllegalArgumentException(
                "El correo ya se encuentra registrado"
            );
        }

        cliente.setIdCliente(null);
        cliente.setSaldo(100.00);

        cliente.setContrasena(
            encoder.encode(cliente.getContrasena())
        );

        return repository.save(cliente);
        
    }

    public Cliente autenticar(String correo, String contrasena) {

    Cliente cliente = repository.findByCorreo(correo)
            .orElse(null);

    if (cliente != null &&
        encoder.matches(contrasena, cliente.getContrasena())) {

        return cliente;
    }

    return null;
}
}
