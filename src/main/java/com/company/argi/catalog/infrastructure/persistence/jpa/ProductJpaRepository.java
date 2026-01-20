package com.company.argi.catalog.infrastructure.persistence.jpa;

import com.company.argi.catalog.infrastructure.persistence.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductJpaRepository extends JpaRepository<ProductEntity, UUID> {
    boolean existsBySku(String sku);
    Page<ProductEntity> findByNameContainingIgnoreCase(String query, Pageable pageable);
}
