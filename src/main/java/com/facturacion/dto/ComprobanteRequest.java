package com.facturacion.dto;

import java.util.List;

public class ComprobanteRequest {
    private ClienteRef cliente;
    private List<LineaRequest> lineas;

    public static class ClienteRef { private Long clienteid; public Long getClienteid(){return clienteid;} public void setClienteid(Long c){this.clienteid=c;} }
    public static class LineaRequest {
        private Integer cantidad;
        private ProductoRef producto;
        public Integer getCantidad(){return cantidad;} public void setCantidad(Integer c){this.cantidad=c;}
        public ProductoRef getProducto(){return producto;} public void setProducto(ProductoRef p){this.producto=p;}
    }
    public static class ProductoRef { private Long productoid; public Long getProductoid(){return productoid;} public void setProductoid(Long p){this.productoid=p;} }

    public ClienteRef getCliente() { return cliente; }
    public void setCliente(ClienteRef cliente) { this.cliente = cliente; }
    public List<LineaRequest> getLineas() { return lineas; }
    public void setLineas(List<LineaRequest> lineas) { this.lineas = lineas; }
}
