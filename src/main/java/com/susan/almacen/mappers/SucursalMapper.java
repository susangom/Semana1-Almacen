package com.susan.almacen.mappers;

import com.susan.almacen.dto.sucursales.SucursalRequest;
import com.susan.almacen.dto.sucursales.SucursalResponse;
import com.susan.almacen.entities.Sucursal;
import org.springframework.stereotype.Component;

@Component
public class SucursalMapper {

    public Sucursal requestAEntidad(SucursalRequest request) {
        return request == null
                ? null
                : Sucursal.crear(request.nombre(), request.direccion());
    }

    public SucursalResponse entidadAResponse(Sucursal sucursal) {
        return sucursal == null
                ? null
                : new SucursalResponse(
                sucursal.getId(),
                sucursal.getNombre(),
                sucursal.getDireccion());
    }
}
