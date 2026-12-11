
package pruebacancat.com.example.demo.models;

import java.math.BigDecimal;
import java.math.RoundingMode;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemCarrito {

    private Integer idProducto;
    private String nombre;
    private String imagenUrl;
    private Double precio;
    private Integer cantidad;
    private Integer stock;

    public BigDecimal getSubtotal() {
        return BigDecimal.valueOf(precio)
                .multiply(BigDecimal.valueOf(cantidad))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
