package com.franquicias.Dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
public class ProductoDto {
    private Long id;

    @NotBlank(message = "El nombre del producto es obligatorio")
    private String nombre;

    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    private Long sucursalId;

    public ProductoDto() {}

    public ProductoDto(Long id, String nombre, Integer stock, Long sucursalId) {
        this.id = id;
        this.nombre = nombre;
        this.stock = stock;
        this.sucursalId = sucursalId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Long getSucursalId() { return sucursalId; }
    public void setSucursalId(Long sucursalId) { this.sucursalId = sucursalId; }
}
