package com.franquicias.Controller;

import com.franquicias.Dto.FranquiciaDto;
import com.franquicias.Dto.StockSucursalDto;
import com.franquicias.Repository.FranquiciaRepository;
import com.franquicias.Service.FranquiciaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/franquicias")
public class FranquiciaController {
    private final FranquiciaService franquiciaService;
    @Autowired
    private final FranquiciaRepository franquiciaRepository;

    public FranquiciaController(FranquiciaService franquiciaService, FranquiciaRepository franquiciaRepository) {
        this.franquiciaService = franquiciaService;
        this.franquiciaRepository = franquiciaRepository;
    }
    @PostMapping
    public ResponseEntity<FranquiciaDto> crearFranquicia(@RequestBody @Valid FranquiciaDto dto) {
        FranquiciaDto creada = franquiciaService.crearFranquicia(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @GetMapping("/{id}/productos/top-stock")
    public ResponseEntity<List<StockSucursalDto>> topStock(@PathVariable Long id) {
        return ResponseEntity.ok(franquiciaService.obtenerTopStockPorSucursal(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FranquiciaDto> actualizarNombre(@PathVariable Long id, @RequestBody Map<String,String> body) {
        return ResponseEntity.ok(franquiciaService.actualizarNombre(id, body.get("nombre")));
    }
    @GetMapping
    public ResponseEntity<List<FranquiciaDto>> listarFranquicias() {
        List<FranquiciaDto> lista = franquiciaRepository.findAll()
                .stream()
                .map(f -> new FranquiciaDto(f.getId(), f.getNombre()))
                .toList();
        return ResponseEntity.ok(lista);
    }

}
