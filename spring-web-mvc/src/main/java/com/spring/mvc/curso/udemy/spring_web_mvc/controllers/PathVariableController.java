package com.spring.mvc.curso.udemy.spring_web_mvc.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.mvc.curso.udemy.spring_web_mvc.models.User;
import com.spring.mvc.curso.udemy.spring_web_mvc.models.dto.ParamDto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



/* Aquí lo que se hace es aceptar parametros variables
 como /api/var/baz/argumentovariable. */

/* Si se coloca @PathVariable(name = mensaje) entonces
 el  @GetMapping("/baz/{mensaje}") */

/* El @GetMapping y el nombre del parámetro deben coincidir
    sino no funcionará la URL */

@RestController
@RequestMapping("/api/var")
public class PathVariableController {
    
    // se están inyectando valores desde
    // el application.properties
    @Value("${config.username}")
    private String username;
    
    @Value("${config.lastname}")
    private String lastname;
    
    // esto es parte de SpEL importante para el idioma
    @Value("#{'${config.listOfValues}'.split(',')}")
    private List<String> valueList;

    @Value("#{${config.valuesMap}}")
    private Map<String, Object> valuesMap;

    @Value("#{${config.valuesMap}.product}")
    private String product;

    @Value("#{${config.valuesMap}.price}")
    private String precio;

    @GetMapping("/baz/{message}")
    public ParamDto baz(@PathVariable(required = false) String message) {
        ParamDto param = new ParamDto();
        param.setMessage(message);
        return param;
    }
    
    //Esta forma permite leer valores de configuración
    @Autowired
    private Environment enviroment;

    // obtener varias variables usando PathVariable
    @GetMapping("/mix/{product}/{id}")
    public Map<String, Object> mixPathVar(@PathVariable String product, @PathVariable Long id) {
        Map<String, Object> json = new HashMap<>();
        json.put("product", product);
        json.put("id", id);

        return json;
    }

    @PostMapping("/create")
    public User create(@RequestBody User user) {
        //TODO: process POST request
        user.setName(user.getName().toUpperCase());
        user.setEmail(user.getEmail().toUpperCase());
        return user;
    }
    
    @GetMapping("/values")
    public Map<String, Object> values(@Value("${config.message}") String message) {
        Map<String, Object> json = new HashMap<>();
        json.put("username", username);
        json.put("lastname", lastname);
        // también se puede inyectar desde properties al parámetro 
        json.put("message", message);
        json.put("message2", enviroment.getProperty("config.message"));
        json.put("code2", enviroment.getProperty("config.code"));
        json.put("valueList", valueList);
        json.put("valueMap", valuesMap);
        json.put("product", product);
        json.put("precio", precio);
        return json;
    }
    
    
}
