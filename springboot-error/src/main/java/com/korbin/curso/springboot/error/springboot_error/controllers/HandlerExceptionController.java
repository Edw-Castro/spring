package com.korbin.curso.springboot.error.springboot_error.controllers;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import com.korbin.curso.springboot.error.springboot_error.exceptions.UserNotFoundException;
import com.korbin.curso.springboot.error.springboot_error.models.Error;

@RestControllerAdvice
public class HandlerExceptionController {
    // Acá es Error no es de java.lang, es de mi models
    // si se va a mapear más de una excepción, se deben usar 
    // las llaves ({ArithmeticException.class, OtraExcepcion.class})
    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<Error> divisionByZero(Exception exception){
        Error error = new Error();
        error.setDate(new Date());
        error.setError("Error división por cero");
        error.setMessage(exception.getMessage());
        error.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        /*
            Primera forma de devolver la respuesta
            return ResponseEntity.internalServerError().body(error);
        */

        // segunda forma de hacerlo
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(error);
    }   

    @ExceptionHandler(NumberFormatException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)    
    public Map<String, Object> numberFormatException(Exception ex){

        Map<String, Object> error = new HashMap<>();
        error.put("date", new Date());
        error.put("error", "numero invalido o incorrector, no tiene formato de digito");
        error.put("message" , ex.getMessage());
        error.put("statys", HttpStatus.INTERNAL_SERVER_ERROR.value());

        return error;
    }
    
    @ExceptionHandler({
        NullPointerException.class,
        HttpMessageNotWritableException.class,
        UserNotFoundException.class
    })
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)    
    public Map<String, Object> userNotFoundException(Exception ex){

        Map<String, Object> error = new HashMap<>();
        error.put("date", new Date());
        error.put("error", "el usuario o el rol no existe");
        error.put("message" , ex.getMessage());
        error.put("statys", HttpStatus.INTERNAL_SERVER_ERROR.value());

        return error;
    }

     @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<Error> notFoundEx (NoHandlerFoundException e){
        Error error = new Error();
        error.setDate(new Date());
        error.setError("Api rest no encontrado");
        error.setMessage(e.getMessage());
        error.setStatus(HttpStatus.NOT_FOUND.value());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(error);
    }

   
}
