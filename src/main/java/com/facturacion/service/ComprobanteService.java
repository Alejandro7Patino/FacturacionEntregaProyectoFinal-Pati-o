package com.facturacion.service;

import com.facturacion.dto.ComprobanteRequest;
import com.facturacion.dto.ComprobanteResponse;
import com.facturacion.model.*;
import com.facturacion.repository.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

@Service
public class ComprobanteService {
    private final ClienteRepository clienteRepo;
    private final ProductoRepository productoRepo;
    private final ComprobanteRepository comprobanteRepo;
    private final RestTemplate restTemplate;
    private final ObjectMapper mapper = new ObjectMapper();

    public ComprobanteService(ClienteRepository clienteRepo, ProductoRepository productoRepo, ComprobanteRepository comprobanteRepo) {
        this.clienteRepo = clienteRepo;
        this.productoRepo = productoRepo;
        this.comprobanteRepo = comprobanteRepo;
        this.restTemplate = new RestTemplate();
    }

    @Transactional
    public ComprobanteResponse crearComprobante(ComprobanteRequest req) {
        List<String> errores = new ArrayList<>();
        // 1. Cliente
        Cliente cliente = null;
        if (req.getCliente() == null || req.getCliente().getClienteid() == null) {
            errores.add("Cliente no informado.");
        } else {
            cliente = clienteRepo.findById(req.getCliente().getClienteid()).orElse(null);
            if (cliente == null) errores.add("Cliente con id " + req.getCliente().getClienteid() + " no existe.");
        }

        Map<Long, Producto> cache = new HashMap<>();
        List<ComprobanteResponse.LineaInfo> respLineas = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        int totalCantidad = 0;

        if (req.getLineas() == null || req.getLineas().isEmpty()) {
            errores.add("No hay lineas en el comprobante.");
        } else {
            for (ComprobanteRequest.LineaRequest lr : req.getLineas()) {
                if (lr == null) continue;
                Long pid = lr.getProducto() == null ? null : lr.getProducto().getProductoid();
                if (pid == null) {
                    errores.add("Producto no informado en una linea.");
                    continue;
                }
                Producto prod = cache.get(pid);
                if (prod == null) prod = productoRepo.findById(pid).orElse(null);
                if (prod == null) { errores.add("Producto con id " + pid + " no existe."); continue; }
                cache.put(pid, prod);

                Integer cantidad = lr.getCantidad();
                if (cantidad == null || cantidad <= 0) {
                    errores.add("Cantidad inválida para producto " + pid);
                    continue;
                }
                if (cantidad > prod.getStock()) {
                    errores.add("Stock insuficiente para producto " + pid + ". Stock actual: " + prod.getStock());
                    continue;
                }

                BigDecimal precioUnitario = prod.getPrecio();
                BigDecimal subtotal = precioUnitario.multiply(BigDecimal.valueOf(cantidad));
                total = total.add(subtotal);
                totalCantidad += cantidad;

                ComprobanteResponse.LineaInfo info = new ComprobanteResponse.LineaInfo();
                info.setProductoid(pid);
                info.setCantidad(cantidad);
                info.setPrecioUnitario(precioUnitario);
                info.setSubtotal(subtotal);
                respLineas.add(info);
            }
        }

        if (!errores.isEmpty()) {
            ComprobanteResponse resp = new ComprobanteResponse();
            resp.setErrores(errores);
            resp.setTotalPrecio(total);
            resp.setTotalCantidad(totalCantidad);
            resp.setLineas(respLineas);
            return resp;
        }

        Instant fecha = obtenerFechaDesdeServicio();

        // Crear comprobante y actualizar stock
        Comprobante comp = new Comprobante();
        comp.setCliente(cliente);
        comp.setFecha(fecha);
        comp.setTotal(total);
        comp.setTotalCantidad(totalCantidad);

        List<LineaComprobante> entidades = new ArrayList<>();
        for (ComprobanteResponse.LineaInfo li : respLineas) {
            Producto p = productoRepo.findById(li.getProductoid()).get();
            p.setStock(p.getStock() - li.getCantidad());
            productoRepo.save(p);

            LineaComprobante ent = new LineaComprobante();
            ent.setCantidad(li.getCantidad());
            ent.setPrecioUnitarioAlVender(li.getPrecioUnitario());
            ent.setSubtotal(li.getSubtotal());
            ent.setProducto(p);
            ent.setComprobante(comp);
            entidades.add(ent);
        }
        comp.setLineas(entidades);
        comprobanteRepo.save(comp);

        ComprobanteResponse resp = new ComprobanteResponse();
        resp.setComprobanteId(comp.getId());
        resp.setFecha(fecha);
        resp.setTotalPrecio(total);
        resp.setTotalCantidad(totalCantidad);
        resp.setErrores(Collections.emptyList());
        resp.setLineas(respLineas);
        return resp;
    }

    private Instant obtenerFechaDesdeServicio() {
        try {
            String url = "http://worldclockapi.com/api/json/utc/now";
            String body = restTemplate.getForObject(url, String.class);
            if (body != null) {
                JsonNode node = mapper.readTree(body);
                // worldclockapi uses "currentDateTime" field like "2025-12-01T15:00Z"
                String fechaStr = node.path("currentDateTime").asText(null);
                if (fechaStr != null && !fechaStr.isEmpty()) {
                    return Instant.parse(fechaStr);
                }
            }
        } catch (Exception ex) {
            // fallback
        }
        return Instant.now();
    }
}
