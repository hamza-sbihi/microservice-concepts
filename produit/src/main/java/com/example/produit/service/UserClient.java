package com.example.produit.service;

import com.example.produit.DTO.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(value = "user-service")
public interface UserClient {

    @GetMapping("/users/comm/{id}")
    Map<String,Object> getUser(@PathVariable Long id);

    @GetMapping("/users/{id}")
    UserDto getMainUser(@PathVariable Long id);
}