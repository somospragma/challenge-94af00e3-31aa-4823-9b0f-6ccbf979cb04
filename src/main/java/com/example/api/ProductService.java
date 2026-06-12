package com.example.api;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    Product createProduct(Product product);
    Optional<Product> getProduct(Long id);
    Optional<Product> updateProduct(Long id, Product product);
    boolean deleteProduct(Long id);
}