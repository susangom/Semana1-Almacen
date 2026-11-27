package com.susan.almacen.mappers;

import com.susan.almacen.dto.ventas.VentaRequest;
import com.susan.almacen.dto.ventas.VentaResponse;
import com.susan.almacen.entities.Venta;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import com.susan.almacen.entities.Sucursal;

import java.math.BigDecimal;


@Component
@RequiredArgsConstructor
public class VentaMapper {

    private final DetalleVentaMapper detalleVentaMapper;
    private final SucursalMapper sucursalMapper;

    public Venta requestAEntidad(VentaRequest request, Sucursal sucursal) {
        return request == null
                ? null
                : Venta.crear(sucursal);
    }
    public VentaResponse entidadAResponse(Venta venta) {
        return venta == null
                ? null
                : new VentaResponse(
                venta.getId(),
                venta.getFecha().toString(),
                venta.getEstadoVenta().name(),
                sucursalMapper.entidadAResponse(venta.getSucursal()),
                venta.getDetalleVentas().stream()
                        .map(detalleVentaMapper::entidadAResponse)
                        .toList(),
                venta.getDetalleVentas().stream()
                        .map(detalle -> detalle.getPrecioProducto()
                                .multiply(BigDecimal.valueOf(
                                        detalle.getCantidadProducto())))
                        .reduce(BigDecimal.ZERO, BigDecimal::add)

        );
    }
}
