package com.company.argi.catalog.application.service;

import com.company.argi.catalog.application.port.in.CreateProductUseCase;
import com.company.argi.catalog.application.port.in.SearchProductsUseCase;
import com.company.argi.catalog.application.port.out.ProductRepository;
import com.company.argi.catalog.domain.model.Product;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class CatalogService implements CreateProductUseCase, SearchProductsUseCase {

    private final ProductRepository repo;

    public CatalogService(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public Product create(String sku, String name, String unit, double basePrice, String currency, long availableQuantity) {
        if (repo.existsBySku(sku)) {
            throw new IllegalStateException("SKU_ALREADY_EXISTS");
        }
        Product p = new Product(UUID.randomUUID(), sku, name, unit, basePrice, currency, availableQuantity, Instant.now());
        return repo.save(p);
    }

    @Override
    public List<Product> search(String query, int page, int pageSize) {
        return repo.searchByName(query == null ? "" : query, page, pageSize);
    }
}
