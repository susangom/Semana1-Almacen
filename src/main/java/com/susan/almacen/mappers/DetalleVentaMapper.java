
package com.susan.almacen.mappers;

import com.susan.almacen.dto.ventas.DetalleVentaRequest;
import com.susan.almacen.dto.ventas.DetalleVentaResponse;
import com.susan.almacen.entities.DetalleVenta;
import com.susan.almacen.entities.Producto;
import com.susan.almacen.entities.Venta;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DetalleVentaMapper {

    public DetalleVenta requestAEntidad(
            DetalleVentaRequest request,
            Producto producto,
            Venta venta) {

        return request == null
                ? null
                : crearDetalle(request, producto, venta);
    }

    private DetalleVenta crearDetalle(
            DetalleVentaRequest request,
            Producto producto,
            Venta venta) {

        DetalleVenta detalle = DetalleVenta.builder()
                .producto(producto)
                .cantidadProducto(request.cantidadProducto())
                .precioProducto(producto.getPrecio())
                .build();

        detalle.asignarVenta(venta);

        return detalle;
    }

    public DetalleVentaResponse entidadAResponse(
            DetalleVenta detalle) {

        return detalle == null
                ? null
                : new DetalleVentaResponse(
                detalle.getProducto().getId(),
                detalle.getProducto().getNombre(),
                detalle.getCantidadProducto(),
                detalle.getPrecioProducto(),
                detalle.getPrecioProducto().multiply(
                        BigDecimal.valueOf(
                                detalle.getCantidadProducto()
                        )
                )
        );
    }
}
