package com.company.argi.catalog.infrastructure.persistence.adapter;

import com.company.argi.catalog.application.port.out.ProductRepository;
import com.company.argi.catalog.domain.model.Product;
import com.company.argi.catalog.infrastructure.mapping.ProductMapper;
import com.company.argi.catalog.infrastructure.persistence.jpa.ProductJpaRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class ProductRepositoryAdapter implements ProductRepository {

    private final ProductJpaRepository jpa;

    public ProductRepositoryAdapter(ProductJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public boolean existsBySku(String sku) {
        return jpa.existsBySku(sku);
    }

    @Override
    public Product save(Product product) {
        var saved = jpa.save(ProductMapper.toEntity(product));
        return ProductMapper.toDomain(saved);
    }

    @Override
    public List<Product> searchByName(String query, int page, int pageSize) {
        var pr = jpa.findByNameContainingIgnoreCase(query, PageRequest.of(Math.max(0, page - 1), pageSize));
        return pr.getContent().stream().map(ProductMapper::toDomain).toList();
    }

    @Override
    public Optional<Product> findById(UUID id) {
        return jpa.findById(id).map(ProductMapper::toDomain);
    }
}
