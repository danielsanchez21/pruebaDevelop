package com.franquicias.Dto;

import java.util.List;

public class StockSucursalDto {
    private Long sucursalId;
    private String sucursalNombre;
    private List<ProductoDto> productos; // puede haber varios productos con stock máximo

    public StockSucursalDto() {}

    public StockSucursalDto(Long sucursalId, String sucursalNombre, List<ProductoDto> productos) {
        this.sucursalId = sucursalId;
        this.sucursalNombre = sucursalNombre;
        this.productos = productos;
    }

    public Long getSucursalId() { return sucursalId; }
    public void setSucursalId(Long sucursalId) { this.sucursalId = sucursalId; }

    public String getSucursalNombre() { return sucursalNombre; }
    public void setSucursalNombre(String sucursalNombre) { this.sucursalNombre = sucursalNombre; }

    public List<ProductoDto> getProductos() { return productos; }
    public void setProductos(List<ProductoDto> productos) { this.productos = productos; }
}
