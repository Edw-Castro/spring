package com.korbin.springboot.di.app.springboot_di.repositories;

import java.util.List;

import com.korbin.springboot.di.app.springboot_di.models.Product;

public interface ProductRepository {
    List<Product> findAll();
    Product findById(Long id);
}
