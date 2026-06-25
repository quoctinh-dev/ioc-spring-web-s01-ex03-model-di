package com.example.product_management.controller;

import com.example.product_management.service.ProductService;
import org.springframework.stereotype.Component;

@Component
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
}
