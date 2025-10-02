package com.variphx.resource_server.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.variphx.resource_server.entities.Product;

@Repository
public interface ProductRepository extends CrudRepository<Product, Long> {
}