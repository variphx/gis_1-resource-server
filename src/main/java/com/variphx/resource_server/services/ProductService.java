package com.variphx.resource_server.services;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.variphx.resource_server.dtos.ProductResponseDto;
import com.variphx.resource_server.entities.ProductPrice;
import com.variphx.resource_server.repositories.ProductRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductService {
    @Autowired
    private final ProductRepository repository;

    public List<ProductResponseDto> findAllProducts() {
        this.repository.findAll().forEach(System.out::println);

        return StreamSupport.stream(this.repository.findAll().spliterator(), true)
                .map((entity) -> ProductResponseDto
                        .builder().id(entity.getId()).name(entity.getName()).createdAt(entity.getCreatedAt()).prices(
                                entity.getProductPrices().stream().collect(
                                        Collectors.toMap((productPrice) -> productPrice.getCurrency().getName(),
                                                ProductPrice::getPrice)))
                        .build())
                .collect(Collectors.toList());
    }
}