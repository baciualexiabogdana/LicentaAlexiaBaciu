package com.example.controller;

import com.example.dto.SubscriptionResponse;
import com.example.model.UserSubscription;
import com.example.service.ISubscriptionPlanService;
import com.example.service.IUserSubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/user_subscription")
public class UserSubscriptionController {
    private final IUserSubscriptionService userSubscriptionService;
    private final ISubscriptionPlanService subscriptionPlanService;

    public UserSubscriptionController(IUserSubscriptionService userSubscriptionService, ISubscriptionPlanService subscriptionPlanService) {
        this.userSubscriptionService = userSubscriptionService;
        this.subscriptionPlanService = subscriptionPlanService;
    }

    @GetMapping
    public ResponseEntity<?> getUserSubscription(Principal user) {
        UserSubscription sub = userSubscriptionService.getActiveSubscriptionByEmail(user.getName());

        if (sub == null) {
            return ResponseEntity.ok().body(null);
        }

        boolean expired = sub.getEndDate().isBefore(LocalDate.now());
        String planName = subscriptionPlanService.getPlanById(sub.getPlanId()).get().getName();
        double planPrice = subscriptionPlanService.getPlanById(sub.getPlanId()).get().getPrice();

        return ResponseEntity.ok(new SubscriptionResponse(
                planName,
                planPrice,
                sub.getEndDate(),
                expired ? "EXPIRED" : "ACTIVE"
        ));
    }
}
