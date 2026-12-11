
package pruebacancat.com.example.demo.services;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

import pruebacancat.com.example.demo.entities.Cliente;
import pruebacancat.com.example.demo.entities.Producto;
import pruebacancat.com.example.demo.entities.Pedido;
import pruebacancat.com.example.demo.entities.DetallePedido;
import pruebacancat.com.example.demo.entities.Direccion;

import pruebacancat.com.example.demo.models.ItemCarrito;

import pruebacancat.com.example.demo.repositories.PedidoRepository;
import pruebacancat.com.example.demo.repositories.DetallePedidoRepository;
import pruebacancat.com.example.demo.repositories.DireccionRepository;

@Service
@RequiredArgsConstructor
public class PagoService {

    private final EntityManager entityManager;
    private final PedidoRepository pedidoRepository;
    private final DetallePedidoRepository detallePedidoRepository;
    private final DireccionRepository direccionRepository;

    @Transactional
    public Pedido realizarPago(
            Integer idCliente,
            List<ItemCarrito> carrito,
            String direccion,
            String distrito,
            String referencia) {

        if (carrito == null || carrito.isEmpty()) {
            throw new IllegalArgumentException(
                    "El carrito está vacío");
        }

        if (direccion == null || direccion.isBlank() ||
            direccion.length() > 255 ||
            distrito == null || distrito.isBlank() ||
            distrito.length() > 100 ||
            (referencia != null && referencia.length() > 255)) {

            throw new IllegalArgumentException(
                    "Completa correctamente la dirección de entrega");
        }

        Cliente cliente = entityManager.find(
                Cliente.class,
                idCliente,
                LockModeType.PESSIMISTIC_WRITE);

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "El cliente no existe");
        }

        BigDecimal total = BigDecimal.ZERO;

        List<ItemCarrito> items = new ArrayList<>(carrito);

        items.sort(Comparator.comparing(
                ItemCarrito ::getIdProducto));

        List<DetallePedido> detalles = new ArrayList<>();

        for (ItemCarrito item : items) {

            Producto producto = entityManager.find(
                    Producto.class,
                    item.getIdProducto(),
                    LockModeType.PESSIMISTIC_WRITE);

            if (producto == null) {
                throw new IllegalArgumentException(
                        "Uno de los productos ya no existe");
            }

            if (item.getCantidad() == null ||
                item.getCantidad() <= 0) {

                throw new IllegalArgumentException(
                        "Cantidad de producto incorrecta");
            }

            if (producto.getStock() < item.getCantidad()) {
                throw new IllegalArgumentException(
                        "Stock insuficiente para "
                        + producto.getNombre());
            }

            BigDecimal subtotal =
                    BigDecimal.valueOf(producto.getPrecio())
                    .multiply(BigDecimal.valueOf(
                            item.getCantidad()))
                    .setScale(2, RoundingMode.HALF_UP);

            total = total.add(subtotal);

            DetallePedido detalle = new DetallePedido();

            detalle.setProducto(producto);
            detalle.setCantidad(item.getCantidad());
            detalle.setPrecio(producto.getPrecio());

            detalles.add(detalle);

            producto.setStock(
                    producto.getStock() - item.getCantidad());
        }

        BigDecimal saldo = BigDecimal.valueOf(
                cliente.getSaldo());

        if (saldo.compareTo(total) < 0) {
            throw new IllegalArgumentException(
                    "No tienes saldo suficiente");
        }

        Direccion nuevaDireccion = new Direccion();

        nuevaDireccion.setCliente(cliente);
        nuevaDireccion.setDireccion(direccion.trim());
        nuevaDireccion.setDistrito(distrito.trim());
        nuevaDireccion.setReferencia(referencia);

        direccionRepository.save(nuevaDireccion);

        Pedido pedido = new Pedido();

        pedido.setCliente(cliente);
        pedido.setDireccion(nuevaDireccion);
        pedido.setFecha(LocalDateTime.now());
        pedido.setTotal(total.doubleValue());
        pedido.setEstado("Pagado");

        pedidoRepository.save(pedido);

        for (DetallePedido detalle : detalles) {

            detalle.setPedido(pedido);

            detallePedidoRepository.save(detalle);
        }

        BigDecimal nuevoSaldo = saldo.subtract(total)
                .setScale(2, RoundingMode.HALF_UP);

        cliente.setSaldo(nuevoSaldo.doubleValue());

        return pedido;
    }
}
