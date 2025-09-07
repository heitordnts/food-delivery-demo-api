package com.home.fooddeli.api.auth;

import com.home.fooddeli.auth.entity.User;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.home.fooddeli.auth.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/register")
    public User register(@Valid @RequestBody UserRegisterReqDto dto) {
        return service.register(dto.email(), dto.password(), dto.role());
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginReqDto dto) {
        return service.login(dto.email(), dto.password());
    }
}