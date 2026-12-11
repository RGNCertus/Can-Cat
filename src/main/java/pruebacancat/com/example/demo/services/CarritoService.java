
package pruebacancat.com.example.demo.services;

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import pruebacancat.com.example.demo.entities.Producto;
import pruebacancat.com.example.demo.models.ItemCarrito;

@Service
@RequiredArgsConstructor
public class CarritoService {

    private final ProductoService productoService;

    @SuppressWarnings("unchecked")
    public List<ItemCarrito> obtenerCarrito(HttpSession session) {

        List<ItemCarrito> carrito =
                (List<ItemCarrito>) session.getAttribute("carrito");

        if (carrito == null) {
            carrito = new ArrayList<>();
            session.setAttribute("carrito", carrito);
        }

        return carrito;
    }

    public void agregarProducto(
            Integer idProducto,
            Integer cantidad,
            HttpSession session) {

        Producto producto = productoService.obtenerPorId(idProducto);

        if (producto == null) {
            throw new IllegalArgumentException(
                    "El producto no existe");
        }

        if (cantidad == null || cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor a cero");
        }

        List<ItemCarrito> carrito = obtenerCarrito(session);

        for (ItemCarrito item : carrito) {

            if (item.getIdProducto().equals(idProducto)) {

                long nuevaCantidad =
                        (long) item.getCantidad() + cantidad;

                if (nuevaCantidad > producto.getStock()) {
                    throw new IllegalArgumentException(
                            "No hay suficiente stock disponible");
                }

                item.setCantidad((int) nuevaCantidad);
                item.setPrecio(producto.getPrecio());
                item.setStock(producto.getStock());

                return;
            }
        }

        if (cantidad > producto.getStock()) {
            throw new IllegalArgumentException(
                    "No hay suficiente stock disponible");
        }

        ItemCarrito item = new ItemCarrito(
                producto.getIdProducto(),
                producto.getNombre(),
                producto.getImagenUrl(),
                producto.getPrecio(),
                cantidad,
                producto.getStock()
        );

        carrito.add(item);
    }

    public void actualizarCantidad(
            Integer idProducto,
            Integer cantidad,
            HttpSession session) {

        Producto producto = productoService.obtenerPorId(idProducto);

        if (producto == null) {
            throw new IllegalArgumentException(
                    "El producto no existe");
        }

        if (cantidad == null || cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor a cero");
        }

        if (cantidad > producto.getStock()) {
            throw new IllegalArgumentException(
                    "No hay suficiente stock disponible");
        }

        for (ItemCarrito item : obtenerCarrito(session)) {

            if (item.getIdProducto().equals(idProducto)) {

                item.setCantidad(cantidad);
                item.setPrecio(producto.getPrecio());
                item.setStock(producto.getStock());

                return;
            }
        }
    }

    public void eliminarProducto(
            Integer idProducto,
            HttpSession session) {

        obtenerCarrito(session).removeIf(
                item -> item.getIdProducto().equals(idProducto)
        );
    }

    public BigDecimal calcularTotal(HttpSession session) {

        BigDecimal total = BigDecimal.ZERO;

        for (ItemCarrito item : obtenerCarrito(session)) {
            total = total.add(item.getSubtotal());
        }

        return total;
    }

    public void vaciarCarrito(HttpSession session) {
        session.removeAttribute("carrito");
    }
}
