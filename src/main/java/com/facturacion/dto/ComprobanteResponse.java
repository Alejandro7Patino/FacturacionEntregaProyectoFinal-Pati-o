package com.facturacion.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public class ComprobanteResponse {
    private Long comprobanteId;
    private Instant fecha;
    private BigDecimal totalPrecio;
    private Integer totalCantidad;
    private List<String> errores;
    private List<LineaInfo> lineas;

    public static class LineaInfo {
        private Long productoid;
        private Integer cantidad;
        private BigDecimal precioUnitario;
        private BigDecimal subtotal;
        public Long getProductoid(){return productoid;} public void setProductoid(Long p){this.productoid=p;}
        public Integer getCantidad(){return cantidad;} public void setCantidad(Integer c){this.cantidad=c;}
        public BigDecimal getPrecioUnitario(){return precioUnitario;} public void setPrecioUnitario(BigDecimal p){this.precioUnitario=p;}
        public BigDecimal getSubtotal(){return subtotal;} public void setSubtotal(BigDecimal s){this.subtotal=s;}
    }

    public Long getComprobanteId() { return comprobanteId; }
    public void setComprobanteId(Long comprobanteId) { this.comprobanteId = comprobanteId; }
    public Instant getFecha() { return fecha; }
    public void setFecha(Instant fecha) { this.fecha = fecha; }
    public BigDecimal getTotalPrecio() { return totalPrecio; }
    public void setTotalPrecio(BigDecimal totalPrecio) { this.totalPrecio = totalPrecio; }
    public Integer getTotalCantidad() { return totalCantidad; }
    public void setTotalCantidad(Integer totalCantidad) { this.totalCantidad = totalCantidad; }
    public List<String> getErrores() { return errores; }
    public void setErrores(List<String> errores) { this.errores = errores; }
    public List<LineaInfo> getLineas() { return lineas; }
    public void setLineas(List<LineaInfo> lineas) { this.lineas = lineas; }
}
