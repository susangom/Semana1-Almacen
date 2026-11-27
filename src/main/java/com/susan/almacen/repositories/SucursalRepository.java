package com.susan.almacen.repositories;

import com.susan.almacen.entities.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface SucursalRepository extends JpaRepository<Sucursal, Long> {

    //SELECT COUNT(*) FROM SUCURSAL WHERE NOMBRE = ?;

    boolean existsByNombreIgnoreCase(String nombre);

    //SELECT COUNT(*) FROM SUCURSAL WHERE NOMBRE = ? AND ID <> ?; consu
    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);
}
