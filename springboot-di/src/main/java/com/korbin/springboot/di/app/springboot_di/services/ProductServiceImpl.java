package com.korbin.springboot.di.app.springboot_di.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.korbin.springboot.di.app.springboot_di.models.Product;
import com.korbin.springboot.di.app.springboot_di.repositories.ProductRepository;

/*  Si esta clase que implementa la interfaz ProductService no tiene un
estereotipo (@Componente, @Service u otro), entonces Spring no va a
poder manejar correctamenta la inyección */

/*  @Service no provee mayor cosa que semantica a diferencia de 
    @Repository */
@Service
public class ProductServiceImpl implements ProductService{


    @Autowired
    private Environment environment;
    /*
        Inyección con value
        @Value("${config.price.tax}")
        private Double tax;
    */

    /*
        La peor forma de hacer inyección es: 
        private ProductRepositoryImpl repository = new ProductRepositoryImpl();
        porque genera alta dependencia
    */ 

    /* 
        Acá es así porque ya se estableció que ProductRepositoryImpl es un
        @Component, entonce java lo maneja
        inyectar la implementación genera alta dependencia
    */
    /*   
        Cuando se inyecta @Autowired y @Qualifier, debe ser en orden
        @Autowired
        @Qualifier("productList")
        private ProductRepository repository;

    */

    /* 
        Aquí se está inyectando desde AppConfig ya que ProductRepositoryJson
        implementa la interfaz ProductRepository.
        Si se le quita el primary al método entonces se usa el nombre del
        método (No de la clase), ya que es el que lleva el @Bean
    */
    @Autowired
    private ProductRepository repository;

    /*
        Aquí el @Qualifier le dice qué implementación debe usar sí o sí, no importa
        si esta no está marcada como @Primary, pero cuidado, porque lo importante
        es que el nombre debe empezar en minúscula.
    */
    /* 
        cuando no se le asigna un nombre, entonces se elige el de la clase que es
        por defecto, en este caso: @Qualifier("productRepositoryImpl") 
    */
    // aquí se debe usar el renombramiento para inyectar.
    /* public ProductServiceImpl(@Qualifier("productList") ProductRepository repository, Environment environment) {
        this.repository = repository;
        this.environment = environment;
    } */
    

    @Override
    public List<Product> findAll() {
        return repository.findAll().stream().map(p -> {
            Double priceTax = p.getPrice() * environment.getProperty("config.price.tax", Double.class);            // esto es para evitar modificación en  el objeto de la memoria, si está en 
            // DB, entonces no se da la modificación.
            // Product newProd = new Product(p.getId(), p.getName(), priceImp.longValue());
            Product newProd = (Product)p.clone();
            newProd.setPrice(priceTax.longValue());
            return newProd;
        }).collect(Collectors.toList());
    }

    @Override
    public Product findById(Long id) {
        return repository.findById(id);
    }
}
