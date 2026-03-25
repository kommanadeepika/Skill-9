package com.klu.controller;

import com.klu.exception.ProductNotFoundException;
import com.klu.model.Product;
import com.klu.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    // Test API
    @GetMapping("/test")
    public String test() {
        return "Product API Working";
    }

    // Add product
    @PostMapping("/add")
    public Product add(@RequestBody Product product) {
        return repo.save(product);
    }

    // Get by name (Exception handling)
    @GetMapping("/name/{name}")
    public Product byName(@PathVariable String name) {
        return repo.findByName(name)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product with name '" + name + "' not found"
                        )
                );
    }

    // Generic error test
    @GetMapping("/test-generic")
    public int testGeneric() {
        return 10 / 0;   // ArithmeticException
    }
}