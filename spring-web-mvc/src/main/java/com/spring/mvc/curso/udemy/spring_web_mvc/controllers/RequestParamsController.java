package com.spring.mvc.curso.udemy.spring_web_mvc.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.mvc.curso.udemy.spring_web_mvc.models.dto.ParamDto;
import com.spring.mvc.curso.udemy.spring_web_mvc.models.dto.ParamMixDto;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/params")
public class RequestParamsController {
    
    // el required es para evitar que si no se pasa nada no de un error
    // cuando se coloca name en @RequestParam se modifica el nombre por
    // parámetro, ahora no es http://localhost:8090/api/params/foo?message=hola
    // sino http://localhost:8090/api/params/foo?mensaje=ahora si
    @GetMapping("/foo")
    public ParamDto foo(@RequestParam(required = false, defaultValue = "No enviaste nada", name = "mensaje") String message) {
        ParamDto param = new ParamDto();
        param.setMessage(message);
        return param;
    }
    
    @GetMapping("/bar") 
    public ParamDto bar(@RequestParam String text, @RequestParam Integer code){
        ParamDto params = new ParamDto();
        params.setMessage(text);
        params.setCode(code);
        return params;
    }

    // Aquí HttpServletRequest tiene más control sobre la petición pero
    // sin tantas automatizaciones como RequestParam, por ejemplo sin
    // conversión de tipos. 
    @GetMapping("/request")
    public ParamMixDto request(HttpServletRequest request) {
        Integer code = 10;
        try {
            code = Integer.parseInt(request.getParameter("code"));
        } catch (NumberFormatException e) {
            // TODO: handle exception
        }
        ParamMixDto params = new ParamMixDto();
        params.setCode(code);
        params.setMessage(request.getParameter("message"));
        return params;
    }
    
}
