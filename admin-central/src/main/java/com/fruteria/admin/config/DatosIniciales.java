package com.fruteria.admin.config;

import com.fruteria.admin.model.Producto;
import com.fruteria.admin.model.Sucursal;
import com.fruteria.admin.repository.ProductoRepository;
import com.fruteria.admin.repository.SucursalRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DatosIniciales implements CommandLineRunner {

    private final SucursalRepository sucursalRepo;
    private final ProductoRepository productoRepo;

    @Override
    public void run(String... args) {
        if (sucursalRepo.count() == 0) {
            sucursalRepo.saveAll(List.of(
                    new Sucursal("SUC-01", "Sucursal Centro"),
                    new Sucursal("SUC-02", "Sucursal Norte")
            ));
            log.info(">> Sucursales de ejemplo creadas");
        }

        if (productoRepo.count() == 0) {
            productoRepo.saveAll(List.of(
                    new Producto("FRU-001", "Plátano", new BigDecimal("22.00"), "KG"),
                    new Producto("FRU-002", "Manzana roja", new BigDecimal("45.00"), "KG"),
                    new Producto("FRU-003", "Aguacate", new BigDecimal("70.00"), "KG"),
                    new Producto("VER-001", "Jitomate", new BigDecimal("28.00"), "KG"),
                    new Producto("ABA-001", "Refresco 600 ml", new BigDecimal("20.00"), "PZA"),
                    new Producto("ABA-002", "Arroz 1 kg", new BigDecimal("32.00"), "PZA"),
                    new Producto("ABA-003", "Frijol negro 1 kg", new BigDecimal("38.00"), "PZA")
            ));
            log.info(">> Catálogo de ejemplo creado");
        }
    }
}