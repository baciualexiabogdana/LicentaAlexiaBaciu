package com.example.controller;

import com.example.model.Role;
import com.example.model.User;
import com.example.service.IUserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@WebFluxTest(UserController.class)
class UserControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private IUserService userService;

    @Test
    void getAllUsers_shouldReturnList() {
        User u = new User();
        u.setEmail("test@test.com");
        u.setUsername("TestUser");
        u.setRole(Role.USER);


        when(userService.getAllUsers()).thenReturn(List.of(u));

        webTestClient.get()
                .uri("/users")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$[0].username").isEqualTo("test@test.com")
                .jsonPath("$[0].role").isEqualTo("USER");
    }

    @Test
    void upgradeToSubscriber_shouldReturnUpdatedUser() {
        User u = new User();
        u.setEmail("test@test.com");
        u.setUsername("TestUser");
        u.setRole(Role.SUBSCRIBER);

        when(userService.upgradeToSubscriber(anyString())).thenReturn(u);

        webTestClient.put()
                .uri("/upgrade/test@test.com")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.role").isEqualTo("SUBSCRIBER")
                .jsonPath("$.username").isEqualTo("test@test.com");
    }
}
