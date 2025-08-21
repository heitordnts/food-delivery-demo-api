package com.toptal.fooddeli.auth.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.toptal.fooddeli.auth.entity.User;
import com.toptal.fooddeli.auth.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/register")
    public String register(@RequestBody UserRegisterReqDto dto) {
        service.register(dto.email(), dto.password(), dto.role());
        return "User registered!";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginReqDto dto) {
        return service.login(dto.email(), dto.password());
    }
}