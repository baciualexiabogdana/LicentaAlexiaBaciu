package com.example.service;

import com.example.config.security.JwtService;
import com.example.dto.Authorization;
import com.example.dto.LoginRequestUser;
import com.example.dto.RegisterRequestUser;
import com.example.model.Role;
import com.example.model.User;
import com.example.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public Authorization register(RegisterRequestUser request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);
        user.setActive(true);
        userRepository.save(user);
        String token = jwtService.generateToken(user.getUsername(), String.valueOf(user.getRole()));
        return new Authorization(token, String.valueOf(user.getRole()), user.getDisplayName());
    }

    public Authorization login(LoginRequestUser request) {
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        String token = jwtService.generateToken(user.getUsername(), String.valueOf(user.getRole()));
        return new Authorization(token, String.valueOf(user.getRole()), user.getDisplayName());
    }
}
