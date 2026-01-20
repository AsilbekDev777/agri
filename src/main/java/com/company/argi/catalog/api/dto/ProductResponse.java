package com.company.argi.catalog.api.dto;

import java.time.Instant;
import java.util.UUID;

public record ProductResponse(
        UUID productId,
        String sku,
        String name,
        String unit,
        double basePrice,
        String currency,
        long availableQuantity,
        Instant createdAt
) {}
