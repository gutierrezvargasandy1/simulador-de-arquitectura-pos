package com.fruteria.admin.repository;

import com.fruteria.admin.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    boolean existsBySku(String sku);

    // Sincronización incremental: solo lo que cambió después de 'desde'
    List<Producto> findByActualizadoEnAfter(Instant desde);
}