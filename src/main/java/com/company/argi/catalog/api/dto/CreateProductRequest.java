package com.company.argi.catalog.api.dto;

import jakarta.validation.constraints.*;

public record CreateProductRequest(
        @NotBlank @Size(max = 64) String sku,
        @NotBlank @Size(max = 200) String name,
        @NotBlank @Size(max = 16) String unit,
        @PositiveOrZero double basePrice,
        @NotBlank @Size(max = 8) String currency,
        @PositiveOrZero long availableQuantity
) {}
