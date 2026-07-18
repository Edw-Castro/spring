package com.spring.mvc.curso.udemy.spring_web_mvc.models.dto;

public class UserDto {
    private String title;
    private String user;
    private String lastname;
    
    public String getTitle() {
        return title;
    }
    public String getUser() {
        return user;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setUser(String user) {
        this.user = user;
    }
    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastname) {
        this.lastname = lastname;
    } 
    
}
