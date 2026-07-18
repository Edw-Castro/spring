package com.korbin.springboot.di.app.springboot_di.repositories;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import com.korbin.springboot.di.app.springboot_di.models.Product;

import tools.jackson.databind.ObjectMapper;

public class ProductRepositoryJson implements ProductRepository {


    private List<Product> list;

    /*
        fijarse bien de dónde viene el Resource, que es de
        import org.springframework.core.io.Resource;
    */
    
    public ProductRepositoryJson(Resource resource){
       redValueJson(resource);
    }

    public ProductRepositoryJson(){
        /* 
            Esta es una forma de obtener la ruta, pero es mucha dependencia, se
            puede hacer mejor con inyección (como en el constructor por parámetros).
        */

        Resource resource = new ClassPathResource("json/product.json");
        // para convertir a un objeto java
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            list = Arrays.asList(objectMapper.readValue(resource.getFile(), Product[].class));
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    private void redValueJson(Resource resource){
         
        
         // para convertir a un objeto java
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            list = Arrays.asList(objectMapper.readValue(resource.getFile(), Product[].class));
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    @Override
    public List<Product> findAll() {
        return list;
    }

    @Override
    public Product findById(Long id) {
        /* 
            return list.stream().filter(p -> {
            return p.getId().equals(id);
            }).findFirst().orElseThrow();
        */
        return list.stream().filter(p -> p.getId().equals(id)).findFirst().orElseThrow();
    }
    
}
