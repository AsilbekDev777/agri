package com.company.argi.catalog.application.port.out;

import com.company.argi.catalog.domain.model.Product;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository {
    boolean existsBySku(String sku);
    Product save(Product product);
    List<Product> searchByName(String query, int page, int pageSize);
    Optional<Product> findById(UUID id);
}
