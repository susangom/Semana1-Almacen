package com.susan.almacen.enums;

import com.susan.almacen.exceptions.DatoInvalidoException;
import com.susan.almacen.utils.StringCustomUtils;
import com.susan.almacen.utils.ValoresNumericosUtils;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter

public enum EstadoVenta {

    REGISTRADA(1l, "Registrada"),
    CANCELADA(0l, "Cancelada");

    private final Long codigo;
    private final String descripcion;

    public static EstadoVenta obtenerEstadoVentaPorDescripcion(String descripcion) {

        StringCustomUtils.validarNoVacio(descripcion, "La descripción es requerida");

        String descripcionNormalizada = StringCustomUtils.normalizarTexto(descripcion);

        for (EstadoVenta estadoVenta : values()) {
            if (StringCustomUtils.normalizarTexto(estadoVenta.descripcion).equalsIgnoreCase(descripcionNormalizada))
                return estadoVenta;
        }
        throw  new DatoInvalidoException("No existe una categoría con la descripción: " + descripcion);
    }

    public static EstadoVenta obtenerEstadoPorCodigo(Long codigo) {

        ValoresNumericosUtils.validarNumeroRequerido(codigo, "El codigo es requerido");

        for (EstadoVenta estadoVenta : values()) {
            if (estadoVenta.codigo.equals(codigo))
                return estadoVenta;
        }

        throw new DatoInvalidoException("No existe una estado de  venta del codigo: " + codigo);
    }
}
