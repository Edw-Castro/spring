package com.korbin.springboot.di.app.springboot_di.repositories;

import java.util.Collections;
import java.util.List;

// import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.korbin.springboot.di.app.springboot_di.models.Product;

/*  @Primary da prioridad al que esté implementando una 
    interfaz compartida, en este caso la de ProductRepository
    Foo va a tener prioridad sobre ProductServiceImpl
    por esta anotación 
*/
// @Primary
@Repository("productFoo")
public class ProductRepositoryFoo implements ProductRepository {

    @Override
    public List<Product> findAll() {
        return Collections.singletonList(new Product(1L,"Asus rogers", 100L ));
    }

    @Override
    public Product findById(Long id) {
        return new Product(1L,"Asus rog", 600L );

    }
    
}
