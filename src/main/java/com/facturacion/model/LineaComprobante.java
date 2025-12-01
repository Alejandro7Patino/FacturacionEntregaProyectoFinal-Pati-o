package com.facturacion.model;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
public class LineaComprobante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer cantidad;
    private BigDecimal precioUnitarioAlVender;
    private BigDecimal subtotal;

    @ManyToOne
    private Producto producto;

    @ManyToOne
    private Comprobante comprobante;

    public LineaComprobante() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    public BigDecimal getPrecioUnitarioAlVender() { return precioUnitarioAlVender; }
    public void setPrecioUnitarioAlVender(java.math.BigDecimal precioUnitarioAlVender) { this.precioUnitarioAlVender = precioUnitarioAlVender; }
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public Comprobante getComprobante() { return comprobante; }
    public void setComprobante(Comprobante comprobante) { this.comprobante = comprobante; }
}
