package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Optional<Product> product = productService.getProductById(id);

        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countProducts() {
        long count = productService.count();
        return ResponseEntity.ok(count);
    }

//    @PostMapping
//    public Product addProduct(@RequestBody Product product) {
////        product.setProductId(products.size() + 1);
////        products.add(product);
////        return product;
//
//    }
}
