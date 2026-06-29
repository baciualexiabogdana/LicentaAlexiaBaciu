package com.example.controller;

import com.example.model.SubscriptionPlan;
import com.example.service.ISubscriptionPlanService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.util.List;

import static org.mockito.Mockito.when;

@WebFluxTest(SubscriptionPlanController.class)
class SubscriptionPlanControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private ISubscriptionPlanService subscriptionPlanService;

    @Test
    void getAllPlans_shouldReturnList() {
        SubscriptionPlan plan = new SubscriptionPlan();
        plan.setId("1");
        plan.setName("Basic");
        plan.setPrice(10.0);

        when(subscriptionPlanService.getAllPlans()).thenReturn(List.of(plan));

        webTestClient.get()
                .uri("/api/subscriptions")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$[0].name").isEqualTo("Basic")
                .jsonPath("$[0].price").isEqualTo(10.0);
    }
}
