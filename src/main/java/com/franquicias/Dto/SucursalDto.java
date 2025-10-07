package com.franquicias.Dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class SucursalDto {
    private Long id;

    @NotBlank(message = "El nombre de la sucursal es obligatorio")
    private String nombre;

    private Long franquiciaId;

    private List<ProductoDto> productos;

    public SucursalDto() {}

    public SucursalDto(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public SucursalDto(Long id, String nombre, Long franquiciaId) {
        this.id = id;
        this.nombre = nombre;
        this.franquiciaId = franquiciaId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Long getFranquiciaId() { return franquiciaId; }
    public void setFranquiciaId(Long franquiciaId) { this.franquiciaId = franquiciaId; }

    public List<ProductoDto> getProductos() { return productos; }
    public void setProductos(List<ProductoDto> productos) { this.productos = productos; }
}
