package com.susan.almacen.dto.Reportes;

import java.math.BigDecimal;

public record ReporteVentasResponse(
        Long idSucursal,
        String nombreSucursal,
        BigDecimal totalFacturado,
        Long cantidadProductosVendidos
) {}
