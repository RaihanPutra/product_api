package com.jamkrindo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jamkrindo.entity.Product;
import com.jamkrindo.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> createProduct(
            @Valid @RequestBody Product product) {

        service.saveProduct(product);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Product added successfully");

    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.getProductById(id));

    }

}