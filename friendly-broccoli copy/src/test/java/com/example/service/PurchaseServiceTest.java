package com.example.service;

import com.example.model.Magazine;
import com.example.model.Purchase;
import com.example.model.UserSubscription;
import com.example.repository.MagazineRepository;
import com.example.repository.PurchaseRepository;
import com.example.repository.UserSubscriptionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PurchaseServiceTest {

    @Mock
    private PurchaseRepository purchaseRepository;

    @Mock
    private MagazineRepository magazineRepository;

    @Mock
    private UserSubscriptionRepository subscriptionRepository;

    @InjectMocks
    private PurchaseService purchaseService;

    @Test
    void getMagazinesOwnedByUser_shouldReturnAll_whenSubscriptionActive() {
        UserSubscription sub = new UserSubscription();
        sub.setEndDate(LocalDate.now().plusDays(5));

        when(subscriptionRepository.findByUserEmailAndStatus("test@test.com", "ACTIVE"))
                .thenReturn(Optional.of(sub));

        List<Magazine> all = List.of(new Magazine(), new Magazine());
        when(magazineRepository.findAll()).thenReturn(all);

        List<Magazine> result = purchaseService.getMagazinesOwnedByUser("test@test.com");

        assertEquals(2, result.size());
        verify(magazineRepository).findAll();
    }

    @Test
    void getMagazinesOwnedByUser_shouldReturnPurchasedOnly_whenNoSubscription() {
        Purchase p = new Purchase();
        p.setMagazineIds(List.of("1", "2"));

        when(purchaseRepository.findByUserEmail("test@test.com"))
                .thenReturn(List.of(p));

        when(subscriptionRepository.findByUserEmailAndStatus("test@test.com", "ACTIVE"))
                .thenReturn(Optional.empty());

        Magazine m1 = new Magazine();
        m1.setId("1");
        Magazine m2 = new Magazine();
        m2.setId("2");

        when(magazineRepository.findAllById(Set.of("1", "2")))
                .thenReturn(List.of(m1, m2));

        List<Magazine> result = purchaseService.getMagazinesOwnedByUser("test@test.com");

        assertEquals(2, result.size());
    }

    @Test
    void canRead_shouldReturnTrue_whenPurchased() {
        when(purchaseRepository.existsByUserEmailAndMagazineIdsContaining("test@test.com", "10"))
                .thenReturn(true);

        boolean result = purchaseService.canRead("10", "test@test.com");

        assertTrue(result);
    }

    @Test
    void canRead_shouldReturnTrue_whenSubscriptionActive() {
        UserSubscription sub = new UserSubscription();
        sub.setEndDate(LocalDate.now().plusDays(3));

        when(purchaseRepository.existsByUserEmailAndMagazineIdsContaining("test@test.com", "10"))
                .thenReturn(false);

        when(subscriptionRepository.findByUserEmailAndStatus("test@test.com", "ACTIVE"))
                .thenReturn(Optional.of(sub));

        boolean result = purchaseService.canRead("10", "test@test.com");

        assertTrue(result);
    }

    @Test
    void canRead_shouldReturnFalse_whenNeitherPurchasedNorSubscribed() {
        when(purchaseRepository.existsByUserEmailAndMagazineIdsContaining("test@test.com", "10"))
                .thenReturn(false);

        when(subscriptionRepository.findByUserEmailAndStatus("test@test.com", "ACTIVE"))
                .thenReturn(Optional.empty());

        boolean result = purchaseService.canRead("10", "test@test.com");

        assertFalse(result);
    }

    @Test
    void markAsPurchased_shouldSaveDigitalAndPhysical() {
        Magazine m1 = new Magazine();
        m1.setId("1");
        m1.setPrice(10.0);

        Magazine m2 = new Magazine();
        m2.setId("2");
        m2.setPrice(20.0);

        when(magazineRepository.findById("1")).thenReturn(Optional.of(m1));
        when(magazineRepository.findById("2")).thenReturn(Optional.of(m2));

        purchaseService.markAsPurchased("test@test.com", "1", "2");

        verify(purchaseRepository, times(2)).save(any(Purchase.class));
    }

    @Test
    void markAsPurchased_shouldSaveOnlyDigital_whenNoPhysical() {
        Magazine m1 = new Magazine();
        m1.setId("1");
        m1.setPrice(10.0);

        when(magazineRepository.findById("1")).thenReturn(Optional.of(m1));

        purchaseService.markAsPurchased("test@test.com", "1", "");

        verify(purchaseRepository, times(1)).save(any(Purchase.class));
    }

    @Test
    void markAsPurchased_shouldSaveOnlyPhysical_whenNoDigital() {
        Magazine m1 = new Magazine();
        m1.setId("1");
        m1.setPrice(10.0);

        when(magazineRepository.findById("1")).thenReturn(Optional.of(m1));

        purchaseService.markAsPurchased("test@test.com", "", "1");

        verify(purchaseRepository, times(1)).save(any(Purchase.class));
    }

    @Test
    void markAsPurchased_shouldSaveNothing_whenEmpty() {
        purchaseService.markAsPurchased("test@test.com", "", "");

        verify(purchaseRepository, never()).save(any());
    }
}
