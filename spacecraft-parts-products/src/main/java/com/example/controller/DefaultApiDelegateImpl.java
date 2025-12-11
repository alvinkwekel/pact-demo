package com.example.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.example.generated.api.DefaultApiDelegate;
import com.example.generated.model.Product;
import com.example.service.ProductService;

@Component
public class DefaultApiDelegateImpl implements DefaultApiDelegate {

    private final ProductService productService;

    public DefaultApiDelegateImpl(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(productService.getAllProducts().stream().toList(), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Product> getProduct(String id) {
        return new ResponseEntity<>(productService.getProduct(id), HttpStatus.OK);
    }
}
