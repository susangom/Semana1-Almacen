package com.susan.almacen.repositories;

import com.susan.almacen.entities.Producto;
import com.susan.almacen.enums.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long>{

    @Query("""
            SELECT p 
            FROM Producto p
            where (:nombre IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')))
            and (:categoria is null or p.categoria = :categoria) 
            and (:precioMax is null or p.precio >= :precioMin)
            and (:precioMin is null or p.precio <= :precioMax) 
            """)
    List<Producto> buscarConFiltros(@Param("nombre") String nombre,
                                   @Param("categoria") Categoria categoria,
                                   @Param("precioMin") BigDecimal precioMin,
                                   @Param("precioMax") BigDecimal precioMax
    );


}
