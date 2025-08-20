package com.example.spring_security.controllers;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_security.controllers.dto.CreateUser;
import com.example.spring_security.entities.User;
import com.example.spring_security.services.UserService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("")
public class AuthController {
    private UserService userService;
    private PasswordEncoder passwordEncoder;

    public AuthController(UserService _userService, PasswordEncoder _passwordEncoder){
        this.userService =_userService;
        this.passwordEncoder = _passwordEncoder;
    }

    @PostMapping("/register")
    public String register(@RequestBody CreateUser createUser) {
        //TODO: process POST request
        User user =new User();
        user.setUsername(createUser.getUsername());
        user.setPassword(passwordEncoder.encode(createUser.getPassword()));
        user.setRole("Subscriber");
        user.setEnabled(true);

        return userService.register(user);
    }
    
}
