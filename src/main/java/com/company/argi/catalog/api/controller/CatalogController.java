package com.company.argi.catalog.api.controller;

import com.company.argi.catalog.api.dto.CreateProductRequest;
import com.company.argi.catalog.api.dto.ProductResponse;
import com.company.argi.catalog.application.port.in.CreateProductUseCase;
import com.company.argi.catalog.application.port.in.SearchProductsUseCase;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/catalog")
public class CatalogController {

    private final CreateProductUseCase createUC;
    private final SearchProductsUseCase searchUC;

    public CatalogController(CreateProductUseCase createUC, SearchProductsUseCase searchUC) {
        this.createUC = createUC;
        this.searchUC = searchUC;
    }

    @PostMapping("/products")
    public ResponseEntity<ProductResponse> create(@RequestBody @Valid CreateProductRequest req) {
        var p = createUC.create(req.sku(), req.name(), req.unit(), req.basePrice(), req.currency(), req.availableQuantity());

        var body = new ProductResponse(p.productId(), p.sku(), p.name(), p.unit(), p.basePrice(), p.currency(), p.availableQuantity(), p.createdAt());

        return ResponseEntity
                .created(URI.create("/api/v1/catalog/products/" + p.productId()))
                .body(body);
    }

    @GetMapping("/products")
    public ResponseEntity<?> search(
            @RequestParam(defaultValue = "") String query,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int pageSize
    ) {
        var list = searchUC.search(query, page, pageSize)
                .stream()
                .map(p -> new ProductResponse(p.productId(), p.sku(), p.name(), p.unit(), p.basePrice(), p.currency(), p.availableQuantity(), p.createdAt()))
                .toList();
        return ResponseEntity.ok(list);
    }
}
