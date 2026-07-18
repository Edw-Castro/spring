package com.korbin.springboot.di.app.springboot_di;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.io.Resource;

import com.korbin.springboot.di.app.springboot_di.repositories.ProductRepository;
import com.korbin.springboot.di.app.springboot_di.repositories.ProductRepositoryJson;

@Configuration
@PropertySource("classpath:config.properties")
public class AppConfig {

    @Value("classpath:json/product.json")
    private Resource resource;

    // aquí se está creando un bean propio, ver más en el markdown 
    // crear-propio-bean.md
    // cuando se anota con @Bean el public se puede omitir
    @Bean
    @Primary
    ProductRepository productRepository() {
        return new ProductRepositoryJson(resource);
    }
}
