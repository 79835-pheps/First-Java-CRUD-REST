package com.example.shop;

import com.example.shop.model.Product;
import com.example.shop.repository.ProductRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/** Inserts example products when the database is empty. */
@Component
public class SampleData implements ApplicationRunner {

    private final ProductRepository productRepository;

    public SampleData(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (productRepository.count() > 0) {
            return;
        }
        productRepository.save(new Product("Laptop Pro 14", "Electronics", new BigDecimal("4299.00")));
        productRepository.save(new Product("Wireless Mouse", "Electronics", new BigDecimal("89.99")));
        productRepository.save(new Product("Desk Lamp", "Home", new BigDecimal("129.50")));
        productRepository.save(new Product("Laptop Backpack", "Accessories", new BigDecimal("199.00")));
    }
}
