package com.fruteria.admin.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductoRequest(
        @NotBlank String sku,
        @NotBlank String nombre,
        @NotNull @DecimalMin("0.01") BigDecimal precio,
        @NotBlank @Pattern(regexp = "KG|PZA", message = "La unidad debe ser KG o PZA") String unidad,
        Boolean activo
) {}