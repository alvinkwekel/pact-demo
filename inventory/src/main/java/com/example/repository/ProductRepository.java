package com.example.repository;

import java.util.Collection;

import com.example.generated.model.Product;

public interface ProductRepository {
    Collection<Product> findAll();

    Product getById(String id);
}
