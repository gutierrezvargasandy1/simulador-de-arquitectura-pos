package com.fruteria.admin.controller;

import com.fruteria.admin.dto.ProductoCatalogoDTO;
import com.fruteria.admin.model.Producto;
import com.fruteria.admin.model.Sucursal;
import com.fruteria.admin.repository.ProductoRepository;
import com.fruteria.admin.repository.SucursalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/sync")
@RequiredArgsConstructor
public class SyncController {

    private final ProductoRepository productoRepo;
    private final SucursalRepository sucursalRepo;

    // La sucursal pregunta: "¿qué cambió en el catálogo desde la última vez?"
    // Sin 'desde' -> catálogo completo (primera vez que se conecta)
    @GetMapping("/catalogo")
    public List<ProductoCatalogoDTO> catalogo(
            @RequestHeader("X-Sucursal") String codigoSucursal,
            @RequestParam(required = false) Instant desde) {

        Sucursal sucursal = validarSucursal(codigoSucursal);

        List<Producto> productos = (desde == null)
                ? productoRepo.findAll()
                : productoRepo.findByActualizadoEnAfter(desde);

        sucursal.setUltimaSincronizacion(Instant.now());
        sucursalRepo.save(sucursal);

        return productos.stream().map(ProductoCatalogoDTO::desde).toList();
    }

    // El central solo atiende a sucursales que él dio de alta
    private Sucursal validarSucursal(String codigo) {
        Sucursal s = sucursalRepo.findByCodigo(codigo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.FORBIDDEN, "Sucursal no registrada: " + codigo));
        if (!s.isActiva()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Sucursal desactivada: " + codigo);
        }
        return s;
    }
}