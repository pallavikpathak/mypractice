package com.example.mypractice.controller;

import com.example.mypractice.entity.Product;
import com.example.mypractice.reository.ProductRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController()
@RequestMapping("/")
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    @GetMapping("products")
    public List<Product> getProducts() {
        return repo.findAll();
    }
    @PostMapping("products")
    public void addProducts() {
        Product p = new Product();
        p.setName("Toys");
        p.setPrice(10.00);
        List<Product> products = new ArrayList<>();
        products.add(p);
        repo.saveAll(products);
    }
}
