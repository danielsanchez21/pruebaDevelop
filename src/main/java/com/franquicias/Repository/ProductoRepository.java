package com.franquicias.Repository;

import com.franquicias.Model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ProductoRepository extends JpaRepository<Producto,Long> {
    List<Producto> findBySucursalId(Long sucursalId);

    List<Producto> findBySucursalIdOrderByStockDesc(Long sucursalId);

    List<Producto> findByNombreContainingIgnoreCase(String nombre);
}
