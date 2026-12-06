package com.example.shop.service;

import com.example.shop.exception.ProductNotFoundException;
import com.example.shop.model.Product;
import com.example.shop.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Logic between the controller and the database.
 */
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAll(String name) {
        if (name == null || name.isBlank()) {
            return productRepository.findAll();
        }
        return productRepository.findByNameContainingIgnoreCase(name.trim());
    }

    public Product getOne(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product add(Product product) {
        product.setId(null);
        return productRepository.save(product);
    }

    public Product replace(Long id, Product newData) {
        Product product = getOne(id);
        product.setName(newData.getName());
        product.setCategory(newData.getCategory());
        product.setPrice(newData.getPrice());
        return productRepository.save(product);
    }

    public void remove(Long id) {
        Product product = getOne(id);
        productRepository.delete(product);
    }

    public long countAll() {
        return count();
    }

    public long count() {
        return productRepository.count();
    }
}
