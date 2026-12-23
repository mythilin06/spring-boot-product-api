
package com.example.demo.controller;

import com.example.demo.model.Product;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    // Create the data
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        products.add(product);
        return product;
    }

    // Retrieve the data
    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }
}
