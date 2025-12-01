package com.facturacion.controller;

import com.facturacion.dto.ComprobanteRequest;
import com.facturacion.dto.ComprobanteResponse;
import com.facturacion.model.Cliente;
import com.facturacion.model.Producto;
import com.facturacion.repository.ClienteRepository;
import com.facturacion.repository.ProductoRepository;
import com.facturacion.service.ComprobanteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ComprobanteController {
    private final ComprobanteService service;
    private final ClienteRepository clienteRepo;
    private final ProductoRepository productoRepo;

    public ComprobanteController(ComprobanteService service, ClienteRepository clienteRepo, ProductoRepository productoRepo) {
        this.service = service; this.clienteRepo = clienteRepo; this.productoRepo = productoRepo;
    }

    @PostMapping("/comprobantes")
    public ResponseEntity<ComprobanteResponse> crear(@RequestBody ComprobanteRequest req) {
        ComprobanteResponse resp = service.crearComprobante(req);
        if (resp.getErrores() != null && !resp.getErrores().isEmpty()) {
            return ResponseEntity.badRequest().body(resp);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    // Helpers to create clientes y productos for testing
    @PostMapping("/clientes")
    public ResponseEntity<Cliente> crearCliente(@RequestBody Cliente c) {
        Cliente saved = clienteRepo.save(c);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PostMapping("/productos")
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto p) {
        Producto saved = productoRepo.save(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/productos/{id}")
    public ResponseEntity<Producto> getProducto(@PathVariable Long id) {
        Optional<Producto> p = productoRepo.findById(id);
        return p.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
