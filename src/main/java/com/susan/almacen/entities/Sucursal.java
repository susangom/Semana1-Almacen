package com.susan.almacen.entities;

import com.susan.almacen.utils.StringCustomUtils;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "SUCURSALES")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Builder

public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SUCURSAL")
    private Long id;

    @Column(name = "NOMBRE", length = 50, nullable = false, unique = true)
    private String nombre;

    @Column(name = "DIRECCION", length = 150, nullable = false)
    private String direccion;

    public static void validarDatos(String nombre, String direccion) {

        StringCustomUtils.ValidarTamanio(nombre, 5, 50,
        "El nombre es requerido y debe tener entrte 5 y 50 caracteres");

        StringCustomUtils.ValidarTamanio(direccion, 10, 150,
                "La direccion es requerida y debe tener entrte 5 y 150 caracteres");
    }

    public void actualizar(String nombre, String direccion) {

        validarDatos(nombre, direccion);

        this.nombre = nombre.trim();
        this.direccion = direccion.trim();
    }

    public static Sucursal crear(String nombre, String direccion) {

        validarDatos(nombre, direccion);

        return Sucursal.builder()
                .nombre(nombre.trim())
                .direccion(direccion.trim())
                .build();
    }
}
