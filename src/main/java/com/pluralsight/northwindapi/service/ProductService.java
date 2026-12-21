package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.model.Supplier;
import com.pluralsight.northwindapi.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAllWithCategory();
    }

    public Optional<Product> getProductById(int id) {
        return productRepository.findById(id);
    }

    public long count() {
        return productRepository.count();
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public boolean productExists(int id) {
        return productRepository.existsById(id);
    }

    public Product updateproduct(int id, Product product) {
        product.setProductId(id);
        return productRepository.save(product);
    }

    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    public List<Product> searchByName(String name) {
        return productRepository.findByProductNameContainingIgnoreCase(name);
    }

    public List<Product> getProductsByCategory(int categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }
}
