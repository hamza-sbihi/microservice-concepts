package com.example.produit.controller;

import com.example.produit.DTO.UserDto;
import com.example.produit.entity.Product;
import com.example.produit.service.ProductService;
import com.example.produit.service.UserClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;
    private final UserClient userClient;

    public ProductController(ProductService service, UserClient userClient) {
        this.service = service;
        this.userClient = userClient;
    }

    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.create(product);
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }

    @GetMapping("/id/{id}")
    public Product getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/comm1/{id}")
    public Map getProduct(@PathVariable Long id) {

        UserDto user = service.getMainUser(id);

        return Map.of(
                "productId", id,
                "ownerV5.2", user,
                "instance", System.getenv("HOSTNAME")
        );
    }
}
