package com.spring.mvc.curso.udemy.spring_web_mvc.models.dto;


public class ParamMixDto {
    
    private String message;

    private Integer code;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }    

    public void setMessage(String message){
        this.message = message;
    }
}
