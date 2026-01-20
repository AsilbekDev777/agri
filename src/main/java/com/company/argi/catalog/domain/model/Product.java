package com.company.argi.catalog.domain.model;

import java.time.Instant;
import java.util.UUID;

public record Product(
        UUID productId,
        String sku,
        String name,
        String unit,
        double basePrice,
        String currency,
        long availableQuantity,
        Instant createdAt
) {}
