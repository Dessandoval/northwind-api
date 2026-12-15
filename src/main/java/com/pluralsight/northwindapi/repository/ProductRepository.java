package com.pluralsight.northwindapi.repository;

import com.pluralsight.northwindapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByProductNameContainingIgnoreCase(String productName);
    List<Product> findByCategoryId(int categoryId);
}