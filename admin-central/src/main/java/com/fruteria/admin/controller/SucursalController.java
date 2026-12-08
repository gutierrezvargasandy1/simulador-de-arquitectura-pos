package com.fruteria.admin.controller;

import com.fruteria.admin.model.Sucursal;
import com.fruteria.admin.repository.SucursalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/sucursales")
@RequiredArgsConstructor
public class SucursalController {

    private final SucursalRepository sucursalRepo;

    @GetMapping
    public List<Sucursal> listar() {
        return sucursalRepo.findAll();
    }

    public record SucursalRequest(String codigo, String nombre) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Sucursal registrar(@RequestBody SucursalRequest req) {
        if (sucursalRepo.existsByCodigo(req.codigo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe la sucursal " + req.codigo());
        }
        return sucursalRepo.save(new Sucursal(req.codigo(), req.nombre()));
    }
}