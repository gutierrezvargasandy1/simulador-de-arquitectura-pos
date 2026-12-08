package com.fruteria.admin.controller;

import com.fruteria.admin.dto.ProductoRequest;
import com.fruteria.admin.model.Producto;
import com.fruteria.admin.repository.ProductoRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoRepository productoRepo;

    @GetMapping
    public List<Producto> listar() {
        return productoRepo.findAll(Sort.by("nombre"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Producto crear(@Valid @RequestBody ProductoRequest req) {
        if (productoRepo.existsBySku(req.sku())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe el SKU " + req.sku());
        }
        return productoRepo.save(new Producto(req.sku(), req.nombre(), req.precio(), req.unidad()));
    }

    // Aquí cambias precios. El SKU NO se puede cambiar: es el enlace con las sucursales.
    // Tampoco hay DELETE: en un POS los productos se DESACTIVAN (activo=false),
    // porque hay ventas que los referencian y las sucursales deben enterarse.
    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable Long id, @Valid @RequestBody ProductoRequest req) {
        Producto p = productoRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));

        p.setNombre(req.nombre());
        p.setPrecio(req.precio());
        p.setUnidad(req.unidad());
        if (req.activo() != null) {
            p.setActivo(req.activo());
        }
        return productoRepo.save(p);
    }
}