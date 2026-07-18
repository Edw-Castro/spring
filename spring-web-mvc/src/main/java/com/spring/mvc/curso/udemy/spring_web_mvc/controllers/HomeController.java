package com.spring.mvc.curso.udemy.spring_web_mvc.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController {
    @GetMapping({"","/","/home"})
    public String home() {
        // El forward no hace un refresh y no pierde los 
        // parámetros de la petición
        // return "forward:/api/details-rest-dto";
        return "redirect:/api/details-rest-dto";
    }
    
}
