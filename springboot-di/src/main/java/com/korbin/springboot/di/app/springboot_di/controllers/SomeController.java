package com.korbin.springboot.di.app.springboot_di.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.korbin.springboot.di.app.springboot_di.models.Product;
import com.korbin.springboot.di.app.springboot_di.services.ProductService;

@RestController
@RequestMapping("/api")
public class SomeController {
    
    // Aquí aunque interface ProductService no tiene ningún
    // Bean, spring se encarga de buscar la implementación
    // y la interfaz no necesita Bean porque  no se instancia.
    @Autowired
    private ProductService service;
    
    @GetMapping
    public List<Product> list(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Product show(@PathVariable Long id) {
        return service.findById(id);
    }
}
