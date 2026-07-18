package com.korbin.springboot.di.app.springboot_di.repositories;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;
// import org.springframework.web.context.annotation.RequestScope;

import com.korbin.springboot.di.app.springboot_di.models.Product;

/*  @RequestScope indica que las acciones hechas durante cada petición
    son de esa única petición, en decir si se dice que se agrega +2 a una variable
    entonces solo se agrega +2 por cada petición, pero no se hace +2 +2 +2 +2
    Aunque lo ideal es que todo sea inmutable y que esto se use para casos especiales,
    como filtros de búsqueda,
    */
// @RequestScope
/* Varia duras request cuando se cierra ventana se destruye */
//@SessionScope
// se renombra esta implementación
@Repository("productList")
public class ProductRepositoryImpl implements ProductRepository {
    
    private List<Product> data;

    public ProductRepositoryImpl() {
        this.data = Arrays.asList(
            new Product(1L, "Memoria corsair 32", 300L),
            new Product(2L, "Cpu intel core i9", 850L),
            new Product(3L, "Teclado Razer Mini 60%", 180L)
        );
    }

    @Override
    public List<Product> findAll(){
        return data;
    }

    @Override
    public Product findById(Long id){
        return data.stream().filter(p -> p.getId().equals(id)).findFirst().orElseThrow(null);
    }

}
