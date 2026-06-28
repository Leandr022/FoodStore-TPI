package com.foodstore.config;

import com.foodstore.enums.Rol;
import com.foodstore.model.Categoria;
import com.foodstore.model.Producto;
import com.foodstore.model.Usuario;
import com.foodstore.repository.CategoriaRepository;
import com.foodstore.repository.ProductoRepository;
import com.foodstore.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public void run(String... args) {
        if (categoriaRepository.count() == 0) {
            Categoria hamburguesas = categoriaRepository.save(new Categoria(
                    "Hamburguesas",
                    "Hamburguesas simples, dobles y especiales",
                    "https://images.unsplash.com/photo-1568901346375-23c9450c58cd"
            ));

            Categoria pizzas = categoriaRepository.save(new Categoria(
                    "Pizzas",
                    "Pizzas clásicas y especiales",
                    "https://images.unsplash.com/photo-1513104890138-7c749659a591"
            ));

            Categoria bebidas = categoriaRepository.save(new Categoria(
                    "Bebidas",
                    "Bebidas frías para acompañar el pedido",
                    "https://images.unsplash.com/photo-1544145945-f90425340c7e"
            ));

            productoRepository.save(new Producto(
                    "Hamburguesa clásica",
                    "Hamburguesa con carne, queso, lechuga y tomate",
                    4500.0,
                    20,
                    true,
                    "https://images.unsplash.com/photo-1568901346375-23c9450c58cd",
                    hamburguesas
            ));

            productoRepository.save(new Producto(
                    "Hamburguesa doble cheddar",
                    "Doble medallón de carne con cheddar y panceta",
                    6200.0,
                    15,
                    true,
                    "https://images.unsplash.com/photo-1550547660-d9450f859349",
                    hamburguesas
            ));

            productoRepository.save(new Producto(
                    "Pizza muzzarella",
                    "Pizza grande con salsa de tomate, muzzarella y aceitunas",
                    7000.0,
                    10,
                    true,
                    "https://images.unsplash.com/photo-1513104890138-7c749659a591",
                    pizzas
            ));

            productoRepository.save(new Producto(
                    "Pizza especial",
                    "Pizza con jamón, morrón, muzzarella y aceitunas",
                    8200.0,
                    8,
                    true,
                    "https://images.unsplash.com/photo-1574071318508-1cdbab80d002",
                    pizzas
            ));

            productoRepository.save(new Producto(
                    "Gaseosa 500ml",
                    "Bebida fría línea cola",
                    1500.0,
                    30,
                    true,
                    "https://images.unsplash.com/photo-1622483767028-3f66f32aef97",
                    bebidas
            ));
        }

        if (usuarioRepository.count() == 0) {
            Usuario admin = new Usuario(
                    "Admin",
                    "FoodStore",
                    "admin@foodstore.com",
                    "1111111111",
                    passwordEncoder.encode("admin123"),
                    Rol.ADMIN
            );

            Usuario cliente = new Usuario(
                    "Juan",
                    "Perez",
                    "juan@email.com",
                    "1234567890",
                    passwordEncoder.encode("usuario123"),
                    Rol.USUARIO
            );

            usuarioRepository.save(admin);
            usuarioRepository.save(cliente);
        }
    }
}