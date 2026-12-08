package com.fruteria.admin.dto;

import com.fruteria.admin.model.Producto;

import java.math.BigDecimal;
import java.time.Instant;

// Este es el "contrato" entre central y sucursales: sin ids internos
public record ProductoCatalogoDTO(
        String sku,
        String nombre,
        BigDecimal precio,
        String unidad,
        boolean activo,
        Instant actualizadoEn
) {
    public static ProductoCatalogoDTO desde(Producto p) {
        return new ProductoCatalogoDTO(
                p.getSku(), p.getNombre(), p.getPrecio(),
                p.getUnidad(), p.isActivo(), p.getActualizadoEn()
        );
    }
}