package com.example.spring_security.controllers.dto;

import lombok.Data;

@Data
public class CreateUser {
    private String username;
    private String password;
}
