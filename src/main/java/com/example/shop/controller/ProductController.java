package com.example.shop.controller;

import com.example.shop.model.Product;
import com.example.shop.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * REST API for products. Request and response bodies are JSON.
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /** GET /api/products  or  GET /api/products?name=phone  -> 200 OK */
    @GetMapping
    public ResponseEntity<List<Product>> list(@RequestParam(required = false) String name) {
        return ResponseEntity.ok(productService.getAll(name));
    }

    /** GET /api/products/{id} -> 200 OK or 404 Not Found */
    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getOne(id));
    }

    /** POST /api/products -> 201 Created or 400 Bad Request */
    @PostMapping
    public ResponseEntity<Product> add(@Valid @RequestBody Product product) {
        Product created = productService.add(product);
        return ResponseEntity.created(URI.create("/api/products/" + created.getId())).body(created);
    }

    /** PUT /api/products/{id} -> 200 OK, 400 Bad Request or 404 Not Found */
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @Valid @RequestBody Product product) {
        return ResponseEntity.ok(productService.replace(id, product));
    }

    /** DELETE /api/products/{id} -> 204 No Content or 404 Not Found */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.remove(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("totalProducts", productService.count());
        stats.put("contributorStudentId", "79835");
        return stats;
    }
}
