package com.example.service;

import java.util.Collection;

import com.example.generated.model.Product;

public interface ProductService {
    Collection<Product> getAllProducts();

    Product getProduct(String id);
}
