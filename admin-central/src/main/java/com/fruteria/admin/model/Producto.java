package com.fruteria.admin.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "productos")
@Getter @Setter @NoArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // El SKU es la "llave de negocio": es lo que comparten central y sucursales.
    // El id NO sirve para eso porque cada BD genera sus propios ids.
    @Column(nullable = false, unique = true, length = 30)
    private String sku;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false, length = 5)
    private String unidad; // KG o PZA

    @Column(nullable = false)
    private boolean activo = true;

    // Clave para la sincronización: las sucursales piden "lo que cambió desde X"
    @Column(nullable = false)
    private Instant actualizadoEn;

    public Producto(String sku, String nombre, BigDecimal precio, String unidad) {
        this.sku = sku;
        this.nombre = nombre;
        this.precio = precio;
        this.unidad = unidad;
    }

    @PrePersist
    @PreUpdate
    void marcarActualizacion() {
        this.actualizadoEn = Instant.now();
    }
}