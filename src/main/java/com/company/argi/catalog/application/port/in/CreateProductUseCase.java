package com.company.argi.catalog.application.port.in;

import com.company.argi.catalog.domain.model.Product;

public interface CreateProductUseCase {
    Product create(String sku, String name, String unit, double basePrice, String currency, long availableQuantity);
}
