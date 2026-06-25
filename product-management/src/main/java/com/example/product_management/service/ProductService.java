package com.example.product_management.service;

import com.example.product_management.model.Product;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product(1L, "iPhone 15 Pro", 25000000));
        products.add(new Product(2L, "MacBook Air M3", 28000000));
        products.add(new Product(3L, "AirPods Pro 2", 6000000));
    }

    public List<Product> getAllProducts() { return products; }
}