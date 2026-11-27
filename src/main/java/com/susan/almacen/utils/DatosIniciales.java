
package com.susan.almacen.utils;

import com.susan.almacen.entities.Producto;
import com.susan.almacen.entities.Sucursal;
import com.susan.almacen.entities.Venta;
import com.susan.almacen.entities.DetalleVenta;
import com.susan.almacen.enums.Categoria;
import com.susan.almacen.repositories.ProductoRepository;
import com.susan.almacen.repositories.SucursalRepository;
import com.susan.almacen.repositories.VentaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class DatosIniciales implements CommandLineRunner {

    private final ProductoRepository productoRepository;
    private final SucursalRepository sucursalRepository;
    private final VentaRepository ventaRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        log.info("========== INICIANDO DATOS INICIALES ==========");
        log.info("Cantidad de productos existentes: {}", productoRepository.count());
        log.info("Cantidad de sucursales existentes: {}", sucursalRepository.count());
        log.info("Cantidad de ventas existentes: {}", ventaRepository.count());

        // PRODUCTOS
        if (productoRepository.count() == 0) {

            productoRepository.saveAll(List.of(
                    new Producto(
                            null,
                            "Laptop Gamer",
                            Categoria.ELECTRONICA,
                            BigDecimal.valueOf(15000),
                            10
                    ),
                    new Producto(
                            null,
                            "Celular",
                            Categoria.ELECTRONICA,
                            BigDecimal.valueOf(5300),
                            15
                    ),
                    new Producto(
                            null,
                            "Laptop",
                            Categoria.ELECTRONICA,
                            BigDecimal.valueOf(4000),
                            3
                    )
            ));

            log.info("Productos de prueba cargados correctamente");
        }

        // SUCURSALES
        if (sucursalRepository.count() == 0) {

            sucursalRepository.saveAll(List.of(
                    new Sucursal(
                            null,
                            "Sucursal Central",
                            "Av. Principal 123"
                    ),
                    new Sucursal(
                            null,
                            "Sucursal Sur",
                            "Calle Sur 789"
                    )
            ));

            log.info("Sucursales cargadas correctamente");
        }

        // VENTAS
        if (ventaRepository.count() == 0) {

            List<Producto> productos = productoRepository.findAll();
            List<Sucursal> sucursales = sucursalRepository.findAll();

            // Buscar productos existentes
            Producto laptopHp = productos.stream()
                    .filter(p -> p.getId().equals(62L))
                    .findFirst()
                    .orElseThrow(() ->
                            new IllegalStateException("No existe el producto Laptop hp"));

            Producto camisaAzul = productos.stream()
                    .filter(p -> p.getId().equals(21L))
                    .findFirst()
                    .orElseThrow(() ->
                            new IllegalStateException("No existe el producto Camisa Azul"));

            Producto laptop = productos.stream()
                    .filter(p -> p.getId().equals(61L))
                    .findFirst()
                    .orElseThrow(() ->
                            new IllegalStateException("No existe el producto Laptop"));
            // Buscar sucursales existentes
            Sucursal central = sucursales.stream()
                    .filter(s -> s.getId().equals(1L))
                    .findFirst()
                    .orElseThrow(() ->
                            new IllegalStateException("No existe la sucursal con ID 1"));

            Sucursal sur = sucursales.stream()
                    .filter(s -> s.getId().equals(2L))
                    .findFirst()
                    .orElseThrow(() ->
                            new IllegalStateException("No existe la sucursal con ID 2"));

            // VENTA 1: REGISTRADA
            Venta venta1 = Venta.crear(central);

            agregarDetalle(venta1, laptopHp, 1);
            agregarDetalle(venta1, camisaAzul, 2);

            ventaRepository.save(venta1);

            // VENTA 2: REGISTRADA
            Venta venta2 = Venta.crear(sur);

            agregarDetalle(venta2, laptop, 1);
            agregarDetalle(venta2, camisaAzul, 1);

            ventaRepository.save(venta2);

            // VENTA 3: CANCELADA
            Venta venta3 = Venta.crear(central);

            agregarDetalle(venta3, laptopHp, 1);
            agregarDetalle(venta3, laptop, 1);

            // Cancelar y devolver inventario
            venta3.cancelar();

            for (DetalleVenta detalle : venta3.getDetalleVentas()) {
                detalle.getProducto()
                        .aumentarCantidad(detalle.getCantidadProducto());
            }

            ventaRepository.save(venta3);

            log.info("Ventas iniciales cargadas correctamente");
        }

        log.info("DATOS INICIALES FINALIZADOS.......... ");
    }

    // MÉTODO PARA AGREGAR DETALLES A LA VENTA
    private void agregarDetalle(
            Venta venta,
            Producto producto,
            int cantidad) {

        producto.descontarCantidad(cantidad);
        productoRepository.save(producto);

        DetalleVenta detalle = DetalleVenta.builder()
                .producto(producto)
                .cantidadProducto(cantidad)
                .precioProducto(producto.getPrecio())
                .build();

        detalle.asignarVenta(venta);
        venta.agregarDetalle(detalle);
    }
}
