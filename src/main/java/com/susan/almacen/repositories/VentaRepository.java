package com.susan.almacen.repositories;

import com.susan.almacen.dto.Reportes.ReporteVentasResponse;
import com.susan.almacen.entities.Venta;
import com.susan.almacen.enums.EstadoVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {

    List<Venta> findAllByEstadoVenta(EstadoVenta estadoVenta);
    @Query("""
    SELECT new com.susan.almacen.dto.Reportes.ReporteVentasResponse(
        s.id,
        s.nombre,
        SUM(d.precioProducto),
        SUM(d.cantidadProducto)
    )
    FROM Venta v
    JOIN v.sucursal s
    JOIN v.detalleVentas d
    WHERE v.estadoVenta = :estado
    GROUP BY s.id, s.nombre
    """)
    List<ReporteVentasResponse> generarReporteVentasPorSucursal(
            @Param("estado") EstadoVenta estado
    );
}
