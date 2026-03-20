package com.test1.Springboot_Api.controller;

import com.test1.Springboot_Api.dto.AuthResponse;
import com.test1.Springboot_Api.dto.RegisterRequest;
import com.test1.Springboot_Api.entity.User;
import com.test1.Springboot_Api.service.UserService;
import com.test1.Springboot_Api.dto.LoginRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")

public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request){

        String token = userService.register(request);

        return new AuthResponse(token);
    }
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request){

        String token = userService.login(
                request.getEmail(),
                request.getPassword()
        );

        return new AuthResponse(token);
    }

}