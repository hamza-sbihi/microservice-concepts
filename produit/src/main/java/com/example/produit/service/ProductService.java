package com.example.produit.service;

import com.example.produit.DTO.UserDto;
import com.example.produit.entity.Product;
import com.example.produit.repository.ProductRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final UserClient userClient;

    public ProductService(ProductRepository repository,UserClient userClient) {

        this.repository = repository;
        this.userClient = userClient;
    }

    public Product create(Product product) {
        return repository.save(product);
    }

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @CircuitBreaker(name = "userService", fallbackMethod = "fallbackUser")
    public UserDto getMainUser(Long id) {
        return userClient.getMainUser(id);
    }

    public UserDto fallbackUser(Long id, Throwable ex) {
        return new UserDto(id, "fallback-user", "fallback@email.com");
    }

}
