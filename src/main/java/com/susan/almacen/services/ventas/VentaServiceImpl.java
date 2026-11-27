
package com.susan.almacen.services.ventas;

import com.susan.almacen.dto.ventas.VentaRequest;
import com.susan.almacen.dto.ventas.VentaResponse;
import com.susan.almacen.entities.*;
import com.susan.almacen.enums.EstadoVenta;
import com.susan.almacen.exceptions.ConflictoException;
import com.susan.almacen.exceptions.DatoInvalidoException;
import com.susan.almacen.mappers.DetalleVentaMapper;
import com.susan.almacen.mappers.VentaMapper;
import com.susan.almacen.repositories.ProductoRepository;
import com.susan.almacen.repositories.SucursalRepository;
import com.susan.almacen.repositories.VentaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;
    private final SucursalRepository sucursalRepository;
    private final VentaMapper ventaMapper;
    private final DetalleVentaMapper detalleVentaMapper;

    @Override
    @Transactional(readOnly = true)
    public List<VentaResponse> listar() {
        return ventaRepository
                .findAllByEstadoVenta(EstadoVenta.REGISTRADA)
                .stream()
                .map(ventaMapper::entidadAResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VentaResponse> listarCanceladas() {
        return ventaRepository
                .findAllByEstadoVenta(EstadoVenta.CANCELADA)
                .stream()
                .map(ventaMapper::entidadAResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public VentaResponse obtenerPorIdActiva(Long id) {

        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() ->
                        new DatoInvalidoException(
                                "La venta no existe"));

        if (venta.getEstadoVenta() != EstadoVenta.REGISTRADA) {
            throw new ConflictoException(
                    "La venta no se encuentra activa");
        }

        return ventaMapper.entidadAResponse(venta);
    }

    @Override
    public VentaResponse registrar(VentaRequest request) {

        if (request == null) {
            throw new DatoInvalidoException(
                    "Los datos de la venta son requeridos");
        }

        Sucursal sucursal = sucursalRepository
                .findById(request.idSucursal())
                .orElseThrow(() ->
                        new DatoInvalidoException(
                                "La sucursal no existe"));

        Venta venta = ventaMapper.requestAEntidad(
                request, sucursal);

        for (var detalleRequest : request.productos()) {

            Producto producto = productoRepository
                    .findById(detalleRequest.idProducto())
                    .orElseThrow(() ->
                            new DatoInvalidoException(
                                    "El producto no existe: "
                                            + detalleRequest.idProducto()));

            producto.descontarCantidad(
                    detalleRequest.cantidadProducto());

            DetalleVenta detalle =
                    detalleVentaMapper.requestAEntidad(
                            detalleRequest, producto, venta);

            venta.agregarDetalle(detalle);
        }

        Venta ventaGuardada = ventaRepository.save(venta);

        log.info("Venta registrada con ID: {}",
                ventaGuardada.getId());

        return ventaMapper.entidadAResponse(ventaGuardada);
    }

    @Override
    public void cancelar(Long id) {

        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() ->
                        new DatoInvalidoException(
                                "La venta no existe"));

        venta.cancelar();

        for (DetalleVenta detalle : venta.getDetalleVentas()) {

            Producto producto = detalle.getProducto();

            producto.aumentarCantidad(
                    detalle.getCantidadProducto());
        }

        log.info("Venta cancelada con ID: {}", id);
    }
}
