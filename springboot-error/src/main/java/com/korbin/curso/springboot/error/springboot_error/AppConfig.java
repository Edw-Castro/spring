package com.korbin.curso.springboot.error.springboot_error;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.korbin.curso.springboot.error.springboot_error.models.domain.User;

@Configuration
public class AppConfig {
   
    @Bean
    public List<User> users(){
        List<User> users = new ArrayList<>();
        users.add(new User(1L, "Arturo", "gutierrez"));
        users.add(new User(2L, "Pepe", "Gonzalez"));
        users.add(new User(3L, "Andres", "rodriguez"));
        return users;
    }
}
