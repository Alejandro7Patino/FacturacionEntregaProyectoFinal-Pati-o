package com.facturacion.model;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Comprobante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Instant fecha;
    private BigDecimal total;
    private Integer totalCantidad;

    @ManyToOne
    private Cliente cliente;

    @OneToMany(mappedBy = "comprobante", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LineaComprobante> lineas = new ArrayList<>();

    public Comprobante() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Instant getFecha() { return fecha; }
    public void setFecha(Instant fecha) { this.fecha = fecha; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    public Integer getTotalCantidad() { return totalCantidad; }
    public void setTotalCantidad(Integer totalCantidad) { this.totalCantidad = totalCantidad; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public List<LineaComprobante> getLineas() { return lineas; }
    public void setLineas(List<LineaComprobante> lineas) { this.lineas = lineas; }
}
