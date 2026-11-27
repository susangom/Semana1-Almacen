package com.susan.almacen.services.sucursales;

import com.susan.almacen.dto.sucursales.SucursalRequest;
import com.susan.almacen.dto.sucursales.SucursalResponse;
import com.susan.almacen.entities.Sucursal;
import com.susan.almacen.exceptions.ConflictoException;
import com.susan.almacen.exceptions.RecursoNoEncontradoException;
import com.susan.almacen.mappers.SucursalMapper;
import com.susan.almacen.repositories.SucursalRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j

public class SucursalServiceImpl implements SucursalService {

    private final SucursalRepository sucursalRepository;

    private final SucursalMapper sucursalMapper;

    @Override
    public List<SucursalResponse> listar(){
        log.info("Listando todas las sucursales");

        return sucursalRepository.findAll().stream()
                .map(sucursalMapper::entidadAResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SucursalResponse obtenerPorId(Long id) {
        return sucursalMapper.entidadAResponse(obtenerSucursalOException(id));
    }

    @Override
    public SucursalResponse registrar(SucursalRequest request) {
        log.info("Registrando la sucursal...");
        Sucursal sucursal = sucursalMapper.requestAEntidad(request);
        sucursalRepository.saveAndFlush(sucursal);

        log.info("Sucursal registrada {} con exito", sucursal.getNombre());

        return sucursalMapper.entidadAResponse(sucursal);
    }

    @Override
    public SucursalResponse actualizar(SucursalRequest request, Long id) {

        Sucursal sucursal = obtenerSucursalOException(id);
        log.info("Actualizando la sucursal {}", id);

        sucursal.actualizar(
                request.nombre().trim(),
                request.direccion());

        return null;
    }

    @Override
    public void eliminar(Long id) {
        Sucursal sucursal= obtenerSucursalOException(id);

        log.info("Eliminando la sucursal {}", id);

        sucursalRepository.delete(sucursal);
        sucursalRepository.flush();
    }

    private Sucursal obtenerSucursalOException(Long id){

        log.info("Buscando Sucursal con id: {}", id);

        return sucursalRepository.findById(id).orElseThrow(
                () -> new RecursoNoEncontradoException(
                        "Sucursal no encontrada con id: " + id));
    }

    private void validarDatosUnicos(SucursalRequest request) {

        log.info("Validando nombre unico...");

        if(sucursalRepository.existsByNombreIgnoreCase(request.nombre().trim()))
            throw new ConflictoException("Ya existe una sucursal con ese nombre de: " + request.nombre());

    }
    private void validarCambiosUnicos(SucursalRequest request, Long id) {

        log.info("Validando nombre unico...");

        if(sucursalRepository.existsByNombreIgnoreCaseAndIdNot(request.nombre().trim(), id))
            throw new ConflictoException("Ya existe una sucursal con el nombre de: " + request.nombre());

    }
}
