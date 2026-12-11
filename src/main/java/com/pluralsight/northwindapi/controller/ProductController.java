package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Product;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product(1, "chia", new BigDecimal("18.00")));
        products.add(new Product(2, "Chang", new BigDecimal("19.00")));
        products.add(new Product(3, "Aniseed Syrup", new BigDecimal("10.00")));
        products.add(new Product(4, "Chef Anton's Cajun Seasoning", new BigDecimal("22.00")));
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        for (Product product : products) {
            if (product.getProductId() == id) {
                return product;
            }
        }
        return null;
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        product.setProductId(products.size() + 1);
        products.add(product);
        return product;

    }
}
