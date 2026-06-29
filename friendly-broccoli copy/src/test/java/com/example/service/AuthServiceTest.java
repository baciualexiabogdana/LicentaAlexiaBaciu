package com.example.service;

import com.example.config.security.JwtService;
import com.example.dto.Authorization;
import com.example.dto.LoginRequestUser;
import com.example.dto.RegisterRequestUser;
import com.example.model.Role;
import com.example.model.User;
import com.example.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    @Test
    void register_shouldThrowException_whenEmailAlreadyExists() {
        RegisterRequestUser req = new RegisterRequestUser();
        req.setEmail("test@test.com");

        when(userRepository.findByEmail("test@test.com"))
                .thenReturn(Optional.of(new User()));

        assertThrows(RuntimeException.class, () -> authService.register(req));
    }

    @Test
    void register_shouldCreateUserAndReturnAuthorization() {
        RegisterRequestUser req = new RegisterRequestUser();
        req.setEmail("test@test.com");
        req.setUsername("TestUser");
        req.setPassword("pass123");

        when(userRepository.findByEmail("test@test.com"))
                .thenReturn(Optional.empty());

        when(passwordEncoder.encode("pass123"))
                .thenReturn("encodedPass");

        when(jwtService.generateToken(anyString(), anyString()))
                .thenReturn("jwt-token");

        Authorization auth = authService.register(req);

        verify(userRepository).save(any(User.class));
        assertEquals("jwt-token", auth.getToken());
        assertEquals("USER", auth.getRole());
        assertEquals("TestUser", auth.getUsername());
    }


    @Test
    void login_shouldThrowException_whenUserNotFound() {
        LoginRequestUser req = new LoginRequestUser();
        req.setEmail("test@test.com");

        when(userRepository.findByEmail("test@test.com"))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> authService.login(req));
    }

    @Test
    void login_shouldThrowException_whenPasswordInvalid() {
        LoginRequestUser req = new LoginRequestUser();
        req.setEmail("test@test.com");
        req.setPassword("wrong");

        User user = new User();
        user.setPassword("encodedPass");

        when(userRepository.findByEmail("test@test.com"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches("wrong", "encodedPass"))
                .thenReturn(false);

        assertThrows(RuntimeException.class, () -> authService.login(req));
    }

    @Test
    void login_shouldReturnAuthorization_whenCredentialsValid() {
        LoginRequestUser req = new LoginRequestUser();
        req.setEmail("test@test.com");
        req.setPassword("correct");

        User user = new User();
        user.setUsername("TestUser");
        user.setEmail("test@test.com");
        user.setPassword("encodedPass");
        user.setRole(Role.USER);

        when(userRepository.findByEmail("test@test.com"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches("correct", "encodedPass"))
                .thenReturn(true);

        // FIX: nu mai folosim argumente exacte
        when(jwtService.generateToken(anyString(), anyString()))
                .thenReturn("jwt-token");

        Authorization auth = authService.login(req);

        assertEquals("jwt-token", auth.getToken());
        assertEquals("USER", auth.getRole());
        assertEquals("TestUser", auth.getUsername()); // username din Authorization
    }

}
