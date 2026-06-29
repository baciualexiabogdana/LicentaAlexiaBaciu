package com.example.service;

import com.example.model.SubscriptionPlan;
import com.example.repository.SubscriptionPlanRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SubscriptionPlanServiceTest {

    @Mock
    private SubscriptionPlanRepository subscriptionPlanRepository;

    @InjectMocks
    private SubscriptionPlanService subscriptionPlanService;

    @Test
    void getAllPlans_shouldReturnList() {
        List<SubscriptionPlan> plans = List.of(
                new SubscriptionPlan(),
                new SubscriptionPlan()
        );

        when(subscriptionPlanRepository.findAll()).thenReturn(plans);

        List<SubscriptionPlan> result = subscriptionPlanService.getAllPlans();

        assertEquals(2, result.size());
        verify(subscriptionPlanRepository).findAll();
    }

    @Test
    void getPlanById_shouldReturnPlan() {
        SubscriptionPlan plan = new SubscriptionPlan();
        plan.setId("123");

        when(subscriptionPlanRepository.findById("123"))
                .thenReturn(Optional.of(plan));

        Optional<SubscriptionPlan> result = subscriptionPlanService.getPlanById("123");

        assertTrue(result.isPresent());
        assertEquals("123", result.get().getId());
    }

    @Test
    void getPlanById_shouldReturnEmpty_whenNotFound() {
        when(subscriptionPlanRepository.findById("123"))
                .thenReturn(Optional.empty());

        Optional<SubscriptionPlan> result = subscriptionPlanService.getPlanById("123");

        assertTrue(result.isEmpty());
    }
}
