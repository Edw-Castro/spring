package com.korbin.curso.springboot.error.springboot_error.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.korbin.curso.springboot.error.springboot_error.exceptions.UserNotFoundException;
import com.korbin.curso.springboot.error.springboot_error.models.domain.User;
import com.korbin.curso.springboot.error.springboot_error.services.UserService;

@RestController
@RequestMapping("/app")
public class AppController {


    @Autowired
    private UserService service;

    @GetMapping
    public String index() {
        int value = Integer.parseInt("10x");
        // int value = 100/ 0;
        System.out.println(value);
        return "ok 200";
    }
    
    @GetMapping("/show/{id}")
    public User show(@PathVariable Long id) {
        User user = service.findById(id).orElseThrow(()->new UserNotFoundException("Error el usuario no existe"));
        /*
            Esto se hace así porque si no hay usuario es null
            y no se puede usar ningún método, pero si se devuelve
            null directamente entonces no da error.
        */
      
        System.out.println(user.getLastName());
        return user;
    }


}

