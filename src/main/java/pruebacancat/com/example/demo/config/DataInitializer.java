package pruebacancat.com.example.demo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pruebacancat.com.example.demo.entities.Categoria;
import pruebacancat.com.example.demo.entities.Producto;
import pruebacancat.com.example.demo.repositories.CategoriaRepository;
import pruebacancat.com.example.demo.repositories.ProductoRepository;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(
            ProductoRepository productoRepo,
            CategoriaRepository categoriaRepo) {

        return args -> {

            Categoria alimentos = obtenerCategoria(
                    categoriaRepo,
                    "Alimentos",
                    "Comida para perros y gatos");

            Categoria juguetes = obtenerCategoria(
                    categoriaRepo,
                    "Juguetes",
                    "Productos para el entretenimiento de mascotas");

            Categoria accesorios = obtenerCategoria(
                    categoriaRepo,
                    "Accesorios",
                    "Accesorios para perros y gatos");

            Categoria higiene = obtenerCategoria(
                    categoriaRepo,
                    "Cuidado e higiene",
                    "Productos para el cuidado de mascotas");

            registrarProducto(
                    productoRepo,
                    "Alimento para perros",
                    85.00,
                    20,
                    "/img/producto1.jpg",
                    alimentos);

            registrarProducto(
                    productoRepo,
                    "Juguete para gatos",
                    18.00,
                    15,
                    "/img/producto2.jpg",
                    juguetes);

            registrarProducto(
                    productoRepo,
                    "Arnés para perros",
                    35.00,
                    25,
                    "/img/producto3.jpg",
                    accesorios);

            registrarProducto(
                    productoRepo,
                    "Alimento para gatos",
                    45.00,
                    30,
                    "/img/producto4.jpg",
                    alimentos);

            registrarProducto(
                    productoRepo,
                    "Shampoo para mascotas",
                    22.00,
                    20,
                    "/img/producto5.jpg",
                    higiene);

            registrarProducto(
                    productoRepo,
                    "Plato de acero inoxidable",
                    25.00,
                    25,
                    "/img/producto6.jpg",
                    accesorios);

            System.out.println("Productos y categorias verificados correctamente.");
        };
    }

    private Categoria obtenerCategoria(
            CategoriaRepository repository,
            String nombre,
            String descripcion) {

        return repository.findFirstByNombreIgnoreCase(nombre)
                .orElseGet(() -> {
                    Categoria categoria = new Categoria();
                    categoria.setNombre(nombre);
                    categoria.setDescripcion(descripcion);
                    return repository.save(categoria);
                });
    }

    private void registrarProducto(
            ProductoRepository repository,
            String nombre,
            Double precio,
            Integer stock,
            String imagenUrl,
            Categoria categoria) {

        Producto producto = repository
                .findFirstByNombreIgnoreCase(nombre)
                .orElseGet(Producto::new);

        if (producto.getIdProducto() == null) {
            producto.setNombre(nombre);
            producto.setPrecio(precio);
            producto.setStock(stock);
        }

        producto.setImagenUrl(imagenUrl);
        producto.setCategoria(categoria);

        repository.save(producto);
    }
}