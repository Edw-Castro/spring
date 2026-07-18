package com.spring.mvc.curso.udemy.spring_web_mvc.controllers;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.mvc.curso.udemy.spring_web_mvc.models.User;
import com.spring.mvc.curso.udemy.spring_web_mvc.models.dto.UserDto;



// el @RestController es la combinación entre @Controller + @ResponseBody
// ya que @ResponseBody indica que la respuesta es json y este se coloca
// encima del método debajo de GET, POST, PUT, DELETE & PATCH 
@RestController
@RequestMapping("/api")
public class UserRestController {
    
    @GetMapping("/details-rest-dto")
    public  UserDto details() {

        // Dto se usa porque se devuelven solo los datos esenciales
        // por ejemplo si un frontend necesita solo nombres, pero no
        // id o foto de perfil de reconomiento, entonces se usa el dto para 
        // colocar los datos esenciales únicamente.
        UserDto userDto = new UserDto();
        User user = new User("Edw", "Cast",null);
        userDto.setUser(user.getName());
        userDto.setLastname(user.getLastname());
        userDto.setTitle("titulo dto");
        return userDto;
    }
    
    @GetMapping("/list-rest")
    public List<User> list(){
        User user = new User("Andr", "Parr", null);
        User user1 = new User("Edw", "Cast", null);
        User user2 = new User("jhon", "Doe", "jhondoe@gmail.com");

        List<User> users = Arrays.asList(user,user1,user2);
        
        users.add(user);
        users.add(user1);
        users.add(user2);

        return users;
    }

    @GetMapping("/details-rest-map")
    public Map<String, Object> detailsMap() {

        // Aquí @RestController sí usa Map, pero de forma diferente a
        // @Controller lo usa como argumento 

        // Aquí se solo se deja HashMap<>() porque se coloca 
        // automáticamente con Map<String, Object> → HashMap<String, Object>
        
        User user = new User("edw", "cast", null);
        Map<String, Object> body =  new HashMap<>();

        body.put("title", "Hola mundo spring");
        body.put("user", user);
        return body;
    }
    
}
