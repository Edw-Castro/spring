package com.spring.mvc.curso.udemy.spring_web_mvc.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.spring.mvc.curso.udemy.spring_web_mvc.models.User;

// Si se trabaja con @Controller es porque se van a trabajar con vistas desde el servidor
@Controller
@RequestMapping("/api")
public class UserController {

    // model permite pasar datos a la vista
    @GetMapping("/details")
    public String details(Model model) {

        User user = new User("EDW", "CAST", "Lol@gmail.com");
        model.addAttribute("title", "Hola Mundo Spring");
        model.addAttribute("user", user);
        
        // también se puede usar Map<String, Object> para mostras
        // public String details(Map<String, Object> model) {
        // model.put("title", "Hola mundo") }
        return "details";
    }
    
    // listas con thymeleaf, es un each en list.html
    @GetMapping("/list")
    public String list(ModelMap model){
        // List<User> users = new ArrayList<>();
        List<User> users = Arrays.asList(
        new User("pepa", "gonzalez", null),
        new User("lalo", "Perez", "lalperez@gmail.com"),
        new User("Jua", "Roe","juaroe@gmail.com"));

        model.addAttribute("users", users);
        model.addAttribute("title", "Listado de usuarios");
        return "list";
        
    }
    
    // El @ModelAttribute guarda el retorno en una "variable" de vista global
    // esto quiere decir que está disponible en cualquier plantilla, bajo
    // el nombre de "users" en este caso.
    @ModelAttribute("users")
    public List<User> usersModel(){
       List<User> users = Arrays.asList(
        new User("pepa", "gonzalez", null),
        new User("lalo", "Perez", "lalperez@gmail.com"),
        new User("Jua", "Roe","juaroe@gmail.com"));
        return users;

    }
}
