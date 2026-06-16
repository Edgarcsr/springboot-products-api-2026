package com.ecsr.productsapi.controller;

import com.ecsr.productsapi.model.Product;
import com.ecsr.productsapi.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("products")
public class ProductController {

    private ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostMapping
    public Product save(@RequestBody Product product) {
        System.out.println("Product received: " + product);
        var id = UUID.randomUUID().toString();
        product.setId(id);
        productRepository.save(product);
        return product;
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable String id) {
        return productRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteProductById(@PathVariable String id) {
        productRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void deleteProductById(@PathVariable String id, @RequestBody Product product) {
        product.setId(id);
        productRepository.save(product);
    }

}
