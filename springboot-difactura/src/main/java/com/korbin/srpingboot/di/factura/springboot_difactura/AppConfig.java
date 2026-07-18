package com.korbin.srpingboot.di.factura.springboot_difactura;
import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.korbin.srpingboot.di.factura.springboot_difactura.models.Item;
import com.korbin.srpingboot.di.factura.springboot_difactura.models.Product;

@Configuration
@PropertySource(value="classpath:data.properties", encoding = "UTF-8")
public class AppConfig {


    /*
        Esto es simulando que se registran dinamicamente, porque spring solo puede 
        manejar lo que ya conoce.
    */
    @Bean
    List<Item> itemsInvoice(){
        Product p1 = new Product("a",100);
        Product p2 = new Product("b", 500);
        return Arrays.asList(new Item(p1, 2), new Item(p2, 4));

    }

    // @Bean
    // @Primary
    // List<Item> itemsInvoiceOffice(){
    //     Product p1 = new Product("Monitor",700);
    //     Product p2 = new Product("Notebook asus", 1500);
    //     Product p3 = new Product("printer HP ",700);
    //     Product p4 = new Product("Escritorio", 1500);
    //     return Arrays.asList(new Item(p1, 2), new Item(p2, 4), new Item(p3, 1), new Item(p4, 5));

    // }
}

// usg - LV - medio/alto
// psv - medio - ofensivo (corner)
// Galatasaray - medio - ofensivo (duda de corner)
// marsella - LV - medio
// atalanta - L
// sommer - inter

// PREMIER