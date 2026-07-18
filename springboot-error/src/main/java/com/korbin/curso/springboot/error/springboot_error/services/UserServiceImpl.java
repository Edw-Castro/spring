package com.korbin.curso.springboot.error.springboot_error.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.korbin.curso.springboot.error.springboot_error.models.domain.User;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private List<User> users;

    @Override
    public List<User> findAll() {
        return users;
    }

    /*
        Se usa el .equals() porque el user es una instancia
        y si se usa el '==' entonces lo que se compara es
        la ubicación en memoria del objeto contra el valor         
    */
    @Override
    public Optional<User> findById(Long id) {
        Optional<User> user = users.stream().filter(usrs -> usrs.getId().equals(id)).findFirst();
        // for (User u : users) {
        //     if (u.getId().equals(id)) {
        //         user = u;
        //         break;
        //     }
        // }


        return user;
    }

}
