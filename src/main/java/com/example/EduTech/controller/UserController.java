package com.example.EduTech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.EduTech.controller.request.LoginRequest;
import com.example.EduTech.controller.request.UserRequest;
import com.example.EduTech.controller.response.LoginResponse;
import com.example.EduTech.controller.response.UserResponse;
import com.example.EduTech.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public UserResponse register(@RequestBody UserRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }
}