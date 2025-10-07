package com.franquicias.Service;

import com.franquicias.Dto.FranquiciaDto;
import com.franquicias.Dto.ProductoDto;
import com.franquicias.Dto.StockSucursalDto;
import com.franquicias.Dto.SucursalDto;
import com.franquicias.Model.Franquicia;
import com.franquicias.Model.Producto;
import com.franquicias.Model.Sucursal;
import com.franquicias.Repository.FranquiciaRepository;
import com.franquicias.Repository.ProductoRepository;
import com.franquicias.Repository.SucursalRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FranquiciaService {
    private final FranquiciaRepository franquiciaRepository;
    private final SucursalRepository sucursalRepository;
    private final ProductoRepository productoRepository;

    public FranquiciaService(FranquiciaRepository franquiciaRepository,
                             SucursalRepository sucursalRepository,
                             ProductoRepository productoRepository) {
        this.franquiciaRepository = franquiciaRepository;
        this.sucursalRepository = sucursalRepository;
        this.productoRepository = productoRepository;
    }

    // Crear franquicia
    public FranquiciaDto crearFranquicia(FranquiciaDto dto) {
        Franquicia f = new Franquicia();
        f.setNombre(dto.getNombre());
        franquiciaRepository.save(f);
        return new FranquiciaDto(f.getId(), f.getNombre());
    }

    // Actualizar nombre
    public FranquiciaDto actualizarNombre(Long id, String nuevoNombre) {
        Franquicia f = franquiciaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Franquicia no encontrada"));
        f.setNombre(nuevoNombre);
        franquiciaRepository.save(f);
        return new FranquiciaDto(f.getId(), f.getNombre());
    }

    // Obtener top-stock por sucursal
    public List<StockSucursalDto> obtenerTopStockPorSucursal(Long franquiciaId) {
        Franquicia f = franquiciaRepository.findById(franquiciaId)
                .orElseThrow(() -> new RuntimeException("Franquicia no encontrada"));

        List<StockSucursalDto> resultado = new ArrayList<>();

        for (Sucursal s : f.getSucursales()) {
            List<Producto> productos = productoRepository.findBySucursalIdOrderByStockDesc(s.getId());
            if (!productos.isEmpty()) {
                int maxStock = productos.get(0).getStock();
                List<ProductoDto> topProductos = productos.stream()
                        .filter(p -> p.getStock() == maxStock)
                        .map(p -> new ProductoDto(p.getId(), p.getNombre(), p.getStock(), s.getId()))
                        .toList();
                resultado.add(new StockSucursalDto(s.getId(), s.getNombre(), topProductos));
            }
        }

        return resultado;
    }

    // Agregar sucursal a franquicia
    public SucursalDto agregarSucursal(Long franquiciaId, SucursalDto dto) {
        Franquicia f = franquiciaRepository.findById(franquiciaId)
                .orElseThrow(() -> new RuntimeException("Franquicia no encontrada"));

        Sucursal s = new Sucursal();
        s.setNombre(dto.getNombre());
        s.setFranquicia(f);

        sucursalRepository.save(s);
        return new SucursalDto(s.getId(), s.getNombre(), f.getId());
    }

    public List<Franquicia> listarFranquicias() {
        return franquiciaRepository.findAll();
    }
}
