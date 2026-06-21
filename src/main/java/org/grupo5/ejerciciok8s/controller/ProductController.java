package org.grupo5.ejerciciok8s.controller;

import org.grupo5.ejerciciok8s.model.Product;
import org.grupo5.ejerciciok8s.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Product getById(
            @PathVariable int id) {
        return service.getById(id);
    }

    @PostMapping
    public Product create(
            @RequestBody Product product) {
        return service.create(product);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable int id) {
        service.delete(id);
    }
}