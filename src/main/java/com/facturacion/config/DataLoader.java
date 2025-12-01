package com.facturacion.config;

import com.facturacion.model.Cliente;
import com.facturacion.model.Producto;
import com.facturacion.repository.ClienteRepository;
import com.facturacion.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner init(ClienteRepository clienteRepo, ProductoRepository productoRepo) {
        return args -> {
            if (clienteRepo.count() == 0) {
                clienteRepo.save(new Cliente("Cliente Prueba"));
            }
            if (productoRepo.count() == 0) {
                productoRepo.save(new Producto("Vela A", new BigDecimal("500.00"), 10));
                productoRepo.save(new Producto("Vela B", new BigDecimal("250.00"), 5));
            }
        };
    }
}
