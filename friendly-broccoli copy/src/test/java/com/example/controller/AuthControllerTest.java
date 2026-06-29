package com.example.controller;

import com.example.dto.Authorization;
import com.example.dto.LoginRequestUser;
import com.example.dto.RegisterRequestUser;
import com.example.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@WebFluxTest(AuthController.class)
class AuthControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private AuthService authService;

    @Test
    void register_shouldReturn200_andAuthorization() {
        Authorization auth = new Authorization("jwt-token", "USER", "TestUser");

        when(authService.register(any(RegisterRequestUser.class)))
                .thenReturn(auth);

        webTestClient.post()
                .uri("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "email": "test@test.com",
                          "username": "TestUser",
                          "password": "1234"
                        }
                        """)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.token").isEqualTo("jwt-token")
                .jsonPath("$.role").isEqualTo("USER")
                .jsonPath("$.username").isEqualTo("TestUser");
    }

    @Test
    void register_shouldReturn400_whenExceptionThrown() {
        when(authService.register(any(RegisterRequestUser.class)))
                .thenThrow(new RuntimeException("Email already exists"));

        webTestClient.post()
                .uri("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "email": "test@test.com",
                          "username": "TestUser",
                          "password": "1234"
                        }
                        """)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody(String.class).isEqualTo("Email already exists");
    }

    @Test
    void login_shouldReturn200_andAuthorization() {
        Authorization auth = new Authorization("jwt-token", "USER", "TestUser");

        when(authService.login(any(LoginRequestUser.class)))
                .thenReturn(auth);

        webTestClient.post()
                .uri("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "email": "test@test.com",
                          "password": "1234"
                        }
                        """)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.token").isEqualTo("jwt-token")
                .jsonPath("$.role").isEqualTo("USER")
                .jsonPath("$.username").isEqualTo("TestUser");
    }

    @Test
    void login_shouldReturn400_whenExceptionThrown() {
        when(authService.login(any(LoginRequestUser.class)))
                .thenThrow(new RuntimeException("Invalid credentials"));

        webTestClient.post()
                .uri("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "email": "test@test.com",
                          "password": "wrong"
                        }
                        """)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody(String.class).isEqualTo("Invalid credentials");
    }
}
