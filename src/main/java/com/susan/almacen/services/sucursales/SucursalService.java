package com.susan.almacen.services.sucursales;

import com.susan.almacen.dto.sucursales.SucursalRequest;
import com.susan.almacen.dto.sucursales.SucursalResponse;
import com.susan.almacen.entities.Sucursal;

import java.util.List;

public interface SucursalService {

    List<SucursalResponse> listar();

    SucursalResponse obtenerPorId(Long id);

    SucursalResponse registrar(SucursalRequest request);

    SucursalResponse actualizar(SucursalRequest request, Long id);

    void eliminar(Long id);
}
