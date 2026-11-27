package com.susan.almacen.dto.ventas;

import com.susan.almacen.dto.sucursales.SucursalResponse;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "Datos de una venta")
public record VentaResponse(

        @Schema(description = "Identificado de la venta", example = "1")
        Long id,

        @Schema(description = "Fecha de la venta", example = "02/09/2026")
        String fecha,

        @Schema(description = "Estado de la venta", example = "Registrada")
        String estado,

        @Schema(description = "Sucursal donde se realizo la venta")
        SucursalResponse sucursal,

        @Schema(description = "Lista de productos venta")
        List<DetalleVentaResponse> detalles,

        @Schema(description = "Total de la venta", example = "15000.00")
        BigDecimal total
) {}
