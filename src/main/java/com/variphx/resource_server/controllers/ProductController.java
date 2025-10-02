package com.variphx.resource_server.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.variphx.resource_server.dtos.ProductResponseDto;
import com.variphx.resource_server.services.ProductService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
public class ProductController {
    @Autowired
    private final ProductService service;

    @GetMapping
    public List<ProductResponseDto> findAllProducts() {
        return this.service.findAllProducts();
    }
}