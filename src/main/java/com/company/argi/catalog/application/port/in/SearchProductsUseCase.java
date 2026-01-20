package com.company.argi.catalog.application.port.in;

import com.company.argi.catalog.domain.model.Product;
import java.util.List;

public interface SearchProductsUseCase {
    List<Product> search(String query, int page, int pageSize);
}
