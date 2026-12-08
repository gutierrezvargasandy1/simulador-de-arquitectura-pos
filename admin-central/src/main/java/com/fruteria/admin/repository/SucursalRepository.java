package com.fruteria.admin.repository;

import com.fruteria.admin.model.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SucursalRepository extends JpaRepository<Sucursal, Long> {

    Optional<Sucursal> findByCodigo(String codigo);

    boolean existsByCodigo(String codigo);
}