package com.example.shop.repository;

import com.example.shop.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Database access. JpaRepository provides findAll, findById, save, deleteById, count, ...
 */
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Spring generates: SELECT * FROM product WHERE lower(name) LIKE lower('%' || ? || '%')
    List<Product> findByNameContainingIgnoreCase(String name);
}
