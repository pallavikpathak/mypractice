package com.example.mypractice.service;

import com.example.mypractice.entity.Product;
import com.example.mypractice.reository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product addProduct(Product product) {
        return repo.save(product);
    }

    public List<Product> getProducts() {
        return repo.findAll();
    }
}