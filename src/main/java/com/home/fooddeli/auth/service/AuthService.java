package com.home.fooddeli.auth.service;


import com.home.fooddeli.config.CustomUserDetails;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.home.fooddeli.auth.constant.Role;
import com.home.fooddeli.auth.entity.User;
import com.home.fooddeli.auth.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public User register(String email, String password, String roleStr) {
        Role role = roleStr == null ? Role.CUSTOMER : Role.valueOf(roleStr);
        if (role.equals(Role.ADMIN)){
           throw new IllegalArgumentException("Role not available");
        }

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email já cadastrado");
        }
        var user = new User(email, passwordEncoder.encode(password), role);
        userRepository.save(user);
        return user;
    }

    public String login(String email, String password) {
        Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));

        CustomUserDetails principal = (CustomUserDetails) auth.getPrincipal();

        String role = principal.getRole().name();
        return jwtService.generateToken(principal.getUsername(), role);
    }

    public User getAuthenticatedUser() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        var userDetails =  (CustomUserDetails) authentication.getPrincipal();
        return userDetails.getUser();
    }

}
