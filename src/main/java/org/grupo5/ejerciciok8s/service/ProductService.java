package org.grupo5.ejerciciok8s.service;

import org.grupo5.ejerciciok8s.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(
                new Product(1,"Computador",5000.0)
        );
        products.add(
                new Product(2,"Pantalla",100.0)
        );
    }

    public List<Product> getAll() {
        return products;
    }

    public Product getById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Product create(Product product) {
        products.add(product);
        return product;
    }

    public void delete(int id) {
        products.removeIf(
                p -> p.getId()== id
        );
    }
}