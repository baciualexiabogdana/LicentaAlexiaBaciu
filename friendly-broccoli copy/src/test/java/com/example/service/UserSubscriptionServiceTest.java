package com.example.service;

import com.example.model.SubscriptionPlan;
import com.example.model.UserSubscription;
import com.example.repository.UserSubscriptionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserSubscriptionServiceTest {

    @Mock
    private UserSubscriptionRepository userSubscriptionRepository;

    @InjectMocks
    private UserSubscriptionService userSubscriptionService;

    @Test
    void createSubscriptionForUser_shouldCreateAndSaveSubscription() {
        SubscriptionPlan plan = new SubscriptionPlan();
        plan.setId("plan123");
        plan.setDurationInDays(30);

        when(userSubscriptionRepository.save(any(UserSubscription.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        UserSubscription result = userSubscriptionService.createSubscriptionForUser(
                "test@test.com",
                plan,
                "stripe_123"
        );

        assertEquals("test@test.com", result.getUserEmail());
        assertEquals("plan123", result.getPlanId());
        assertEquals("ACTIVE", result.getStatus());
        assertEquals("stripe_123", result.getStripeSubscriptionId());
        assertEquals(LocalDate.now().plusDays(30), result.getEndDate());

        verify(userSubscriptionRepository).save(any(UserSubscription.class));
    }

    @Test
    void getActiveSubscriptionByEmail_shouldReturnSubscription() {
        UserSubscription sub = new UserSubscription();
        sub.setStatus("ACTIVE");

        when(userSubscriptionRepository.findByUserEmailAndStatus("test@test.com", "ACTIVE"))
                .thenReturn(Optional.of(sub));

        UserSubscription result = userSubscriptionService.getActiveSubscriptionByEmail("test@test.com");

        assertNotNull(result);
    }

    @Test
    void getActiveSubscriptionByEmail_shouldReturnNull_whenNotFound() {
        when(userSubscriptionRepository.findByUserEmailAndStatus("test@test.com", "ACTIVE"))
                .thenReturn(Optional.empty());

        UserSubscription result = userSubscriptionService.getActiveSubscriptionByEmail("test@test.com");

        assertNull(result);
    }

    @Test
    void isSubscriptionExpired_shouldReturnTrue_whenNoActiveSubscription() {
        when(userSubscriptionRepository.findByUserEmailAndStatus("test@test.com", "ACTIVE"))
                .thenReturn(Optional.empty());

        assertTrue(userSubscriptionService.isSubscriptionExpired("test@test.com"));
    }

    @Test
    void isSubscriptionExpired_shouldReturnTrue_whenExpired() {
        UserSubscription sub = new UserSubscription();
        sub.setEndDate(LocalDate.now().minusDays(1));

        when(userSubscriptionRepository.findByUserEmailAndStatus("test@test.com", "ACTIVE"))
                .thenReturn(Optional.of(sub));

        assertTrue(userSubscriptionService.isSubscriptionExpired("test@test.com"));
    }

    @Test
    void isSubscriptionExpired_shouldReturnFalse_whenActive() {
        UserSubscription sub = new UserSubscription();
        sub.setEndDate(LocalDate.now().plusDays(5));

        when(userSubscriptionRepository.findByUserEmailAndStatus("test@test.com", "ACTIVE"))
                .thenReturn(Optional.of(sub));

        assertFalse(userSubscriptionService.isSubscriptionExpired("test@test.com"));
    }

    @Test
    void getSubscriptionsByEmail_shouldReturnList() {
        List<UserSubscription> list = List.of(new UserSubscription(), new UserSubscription());

        when(userSubscriptionRepository.findByUserEmail("test@test.com"))
                .thenReturn(list);

        List<UserSubscription> result = userSubscriptionService.getSubscriptionsByEmail("test@test.com");

        assertEquals(2, result.size());
    }

    @Test
    void expireActiveSubscription_shouldSetStatusToExpired() {
        UserSubscription sub = new UserSubscription();
        sub.setStatus("ACTIVE");

        when(userSubscriptionRepository.findByUserEmailAndStatus("test@test.com", "ACTIVE"))
                .thenReturn(Optional.of(sub));

        userSubscriptionService.expireActiveSubscription("test@test.com");

        assertEquals("EXPIRED", sub.getStatus());
        verify(userSubscriptionRepository).save(sub);
    }

    @Test
    void expireActiveSubscription_shouldDoNothing_whenNoActiveSubscription() {
        when(userSubscriptionRepository.findByUserEmailAndStatus("test@test.com", "ACTIVE"))
                .thenReturn(Optional.empty());

        userSubscriptionService.expireActiveSubscription("test@test.com");

        verify(userSubscriptionRepository, never()).save(any());
    }

    @Test
    void existsByStripeSubscriptionId_shouldReturnTrue() {
        when(userSubscriptionRepository.existsByStripeSubscriptionId("stripe_123"))
                .thenReturn(true);

        assertTrue(userSubscriptionService.existsByStripeSubscriptionId("stripe_123"));
    }

    @Test
    void existsByStripeSubscriptionId_shouldReturnFalse() {
        when(userSubscriptionRepository.existsByStripeSubscriptionId("stripe_123"))
                .thenReturn(false);

        assertFalse(userSubscriptionService.existsByStripeSubscriptionId("stripe_123"));
    }

    @Test
    void cancelActiveSubscription_shouldCancelAndReturnTrue() {
        UserSubscription sub = new UserSubscription();
        sub.setStatus("ACTIVE");

        when(userSubscriptionRepository.findByUserEmailAndStatus("test@test.com", "ACTIVE"))
                .thenReturn(Optional.of(sub));

        boolean result = userSubscriptionService.cancelActiveSubscription("test@test.com");

        assertTrue(result);
        assertEquals("CANCELLED", sub.getStatus());
        verify(userSubscriptionRepository).save(sub);
    }

    @Test
    void cancelActiveSubscription_shouldReturnFalse_whenNoActiveSubscription() {
        when(userSubscriptionRepository.findByUserEmailAndStatus("test@test.com", "ACTIVE"))
                .thenReturn(Optional.empty());

        boolean result = userSubscriptionService.cancelActiveSubscription("test@test.com");

        assertFalse(result);
        verify(userSubscriptionRepository, never()).save(any());
    }
}
