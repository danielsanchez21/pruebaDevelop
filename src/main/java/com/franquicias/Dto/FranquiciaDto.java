package com.franquicias.Dto;

import java.util.List;
import jakarta.validation.constraints.NotBlank;
public class FranquiciaDto {

    private Long id; // Opcional para creación, necesario para respuesta y actualizaciones

    @NotBlank(message = "El nombre de la franquicia es obligatorio")
    private String nombre;

    // Opcional: listar sucursales si quieres devolverlas en la respuesta
    private List<SucursalDto> sucursales;

    // Constructor vacío
    public FranquiciaDto() {}

    // Constructor con todos los campos
    public FranquiciaDto(Long id, String nombre, List<SucursalDto> sucursales) {
        this.id = id;
        this.nombre = nombre;
        this.sucursales = sucursales;
    }

    // Constructor simple (solo id y nombre)
    public FranquiciaDto(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public List<SucursalDto> getSucursales() { return sucursales; }
    public void setSucursales(List<SucursalDto> sucursales) { this.sucursales = sucursales; }
}
