package com.example.service;

import com.example.dto.CheckoutRequest;
import com.example.dto.CheckoutResponse;
import com.example.dto.DigitalPurchaseRequest;
import com.example.dto.PhysicalPurchaseRequest;
import com.example.model.Magazine;
import com.example.model.Purchase;
import com.example.model.UserSubscription;
import com.example.repository.MagazineRepository;
import com.example.repository.PurchaseRepository;
import com.example.repository.UserRepository;
import com.example.repository.UserSubscriptionRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PurchaseService implements IPurchaseService{
    private final PurchaseRepository purchaseRepository;
    private final MagazineRepository magazineRepository;
    private final UserRepository userRepository;
    private final UserSubscriptionRepository subscriptionRepository;
    private final PaymentService paymentService;

    public PurchaseService(PurchaseRepository purchaseRepository,
                           MagazineRepository magazineRepository,
                           UserRepository userRepository,
                           UserSubscriptionRepository subscriptionRepository, PaymentService paymentService) {
        this.purchaseRepository = purchaseRepository;
        this.magazineRepository = magazineRepository;
        this.userRepository = userRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.paymentService = paymentService;
    }

    public CheckoutResponse checkout(CheckoutRequest req, String userEmail) {

        userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        validateMagazines(req.getDigitalMagazineIds());
        validateMagazines(req.getPhysicalMagazineIds());

        double total = calculateTotal(req);

        if (req.getPhysicalMagazineIds() != null &&
                !req.getPhysicalMagazineIds().isEmpty() &&
                req.getShippingAddress() == null) {
            throw new RuntimeException("Shipping address required for physical items");
        }

        String transactionId = paymentService.processPayment(req.getPaymentToken(), total);

        if (req.getDigitalMagazineIds() != null && !req.getDigitalMagazineIds().isEmpty()) {
            Purchase digitalPurchase = new Purchase(
                    userEmail,
                    Date.from(Instant.now()),
                    transactionId,
                    total,
                    req.getDigitalMagazineIds(),
                    true
            );
            purchaseRepository.save(digitalPurchase);
        }

        if (req.getPhysicalMagazineIds() != null && !req.getPhysicalMagazineIds().isEmpty()) {
            Purchase physicalPurchase = new Purchase(
                    userEmail,
                    Date.from(Instant.now()),
                    transactionId,
                    total,
                    req.getPhysicalMagazineIds(),
                    false
            );
            purchaseRepository.save(physicalPurchase);
        }

        return new CheckoutResponse("success", transactionId);
    }

    private void validateMagazines(List<String> magazineIds) {
        if (magazineIds == null) return;
        for (String id : magazineIds) {
            magazineRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Magazine not found: " + id));
        }
    }

    private double calculateTotal(CheckoutRequest req) {
        double total = 0.0;

        if (req.getDigitalMagazineIds() != null) {
            total += req.getDigitalMagazineIds().stream()
                    .map(id -> magazineRepository.findById(id)
                            .orElseThrow(() -> new RuntimeException("Magazine not found: " + id)))
                    .mapToDouble(Magazine::getPrice)
                    .sum();
        }

        if (req.getPhysicalMagazineIds() != null) {
            total += req.getPhysicalMagazineIds().stream()
                    .map(id -> magazineRepository.findById(id)
                            .orElseThrow(() -> new RuntimeException("Magazine not found: " + id)))
                    .mapToDouble(Magazine::getPrice)
                    .sum();
        }

        return total;
    }

    @Override
    public Purchase buyPhysical(PhysicalPurchaseRequest req) {

        for (String id : req.getMagazineIds()) {
            magazineRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Magazine not found: " + id));
        }

        Purchase purchase = new Purchase(
                null,
                Date.from(Instant.now()),
                null,
                req.getAmount(),
                req.getMagazineIds(),
                false
        );

        return purchaseRepository.save(purchase);
    }

    @Override
    public List<Magazine> getMagazinesOwnedByUser(String userEmail) {
        List<Purchase> purchases = purchaseRepository.findByUserEmail(userEmail);

        boolean activeSubscription = isSubscriptionActive(userEmail);

        if (activeSubscription) {
            return magazineRepository.findAll();
        }

        Set<String> magazineIds = purchases.stream()
                .flatMap(p -> p.getMagazineIds().stream())
                .collect(Collectors.toSet());

        return magazineRepository.findAllById(magazineIds);
    }


    @Override
    public Purchase buyDigital(DigitalPurchaseRequest req, String userEmail) {

        userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        for (String id : req.getMagazineIds()) {
            magazineRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Magazine not found: " + id));
        }

        boolean activeSubscription = isSubscriptionActive(userEmail);

        double total = req.getMagazineIds().stream()
                .map(id -> magazineRepository.findById(id).get().getPrice())
                .mapToDouble(Double::doubleValue)
                .sum();

        Purchase purchase = new Purchase(
                userEmail,
                Date.from(Instant.now()),
                null,
                total,
                req.getMagazineIds(),
                true
        );

        return purchaseRepository.save(purchase);
    }

    public boolean canRead(String magazineId, String userEmail) {

        boolean purchased = purchaseRepository
                .existsByUserEmailAndMagazineIdsContaining(userEmail, magazineId);

        boolean activeSubscription = isSubscriptionActive(userEmail);

        return purchased || activeSubscription;
    }

    public void markAsPurchased(String email, String digitalCsv, String physicalCsv) {

        List<String> digitalIds = digitalCsv == null || digitalCsv.isEmpty()
                ? List.of()
                : List.of(digitalCsv.split(","));

        List<String> physicalIds = physicalCsv == null || physicalCsv.isEmpty()
                ? List.of()
                : List.of(physicalCsv.split(","));

        double total = 0;

        for (String id : digitalIds) {
            total += magazineRepository.findById(id).get().getPrice();
        }

        for (String id : physicalIds) {
            total += magazineRepository.findById(id).get().getPrice();
        }

        if (!digitalIds.isEmpty()) {
            Purchase digitalPurchase = new Purchase(
                    email,
                    new Date(),
                    "STRIPE-" + System.currentTimeMillis(),
                    total,
                    digitalIds,
                    true
            );
            purchaseRepository.save(digitalPurchase);
        }

        if (!physicalIds.isEmpty()) {
            Purchase physicalPurchase = new Purchase(
                    email,
                    new Date(),
                    "STRIPE-" + System.currentTimeMillis(),
                    total,
                    physicalIds,
                    false
            );
            purchaseRepository.save(physicalPurchase);
        }
    }

    private boolean isSubscriptionActive(String userEmail) {
        UserSubscription subscription = subscriptionRepository
                .findByUserEmailAndStatus(userEmail, "ACTIVE")
                .orElse(null);

        if (subscription == null) return false;

        return !subscription.getEndDate().isBefore(LocalDate.now());
    }
}
