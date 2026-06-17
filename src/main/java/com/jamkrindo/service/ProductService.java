package com.jamkrindo.service;

import org.springframework.stereotype.Service;

import com.jamkrindo.exception.ProductNotFoundException;
import com.jamkrindo.entity.Product;
import com.jamkrindo.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public void saveProduct(Product product) {
        repository.saveProduct(product);
    }

    public Product getProductById(Long id) {

        Product product = repository.findProductById(id);

        if (product == null) {
            throw new ProductNotFoundException("Product not found with id : " + id);
        }

        return product;
    }

}