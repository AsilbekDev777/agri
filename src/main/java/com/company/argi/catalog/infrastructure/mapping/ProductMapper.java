package com.company.argi.catalog.infrastructure.mapping;

import com.company.argi.catalog.domain.model.Product;
import com.company.argi.catalog.infrastructure.persistence.entity.ProductEntity;

public final class ProductMapper {
    private ProductMapper(){}

    public static ProductEntity toEntity(Product p) {
        ProductEntity e = new ProductEntity();
        e.setProductId(p.productId());
        e.setSku(p.sku());
        e.setName(p.name());
        e.setUnit(p.unit());
        e.setBasePrice(p.basePrice());
        e.setCurrency(p.currency());
        e.setAvailableQuantity(p.availableQuantity());
        e.setCreatedAt(p.createdAt());
        return e;
    }

    public static Product toDomain(ProductEntity e) {
        return new Product(e.getProductId(), e.getSku(), e.getName(), e.getUnit(),
                e.getBasePrice(), e.getCurrency(), e.getAvailableQuantity(), e.getCreatedAt());
    }
}
