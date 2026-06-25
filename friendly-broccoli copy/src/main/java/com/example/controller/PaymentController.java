package com.example.controller;

import com.example.dto.CheckoutRequest;
import com.example.model.SubscriptionPlan;
import com.example.model.UserSubscription;
import com.example.service.*;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Subscription;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:3000")
public class PaymentController {

    @Value("${stripe.secret.key}")
    private String stripeSecretKey;

    private final IMagazineService magazineService;
    private final ISubscriptionPlanService subscriptionPlanService;
    private final IUserSubscriptionService userSubscriptionService;
    private final IUserService userService;
    private final EmailService emailService;

    public PaymentController(IMagazineService magazineService, ISubscriptionPlanService subscriptionPlanService, IUserSubscriptionService userSubscriptionService, IUserService userService, EmailService emailService) {
        this.magazineService = magazineService;
        this.subscriptionPlanService = subscriptionPlanService;
        this.userSubscriptionService = userSubscriptionService;
        this.userService = userService;
        this.emailService = emailService;
    }

    @PostMapping("/create-session")
    public ResponseEntity<?> createCheckoutSession(
            @RequestBody CheckoutRequest req, Principal principal
    ) throws StripeException {

        Stripe.apiKey = stripeSecretKey;


        double total = req.getTotal();

        SessionCreateParams params = SessionCreateParams.builder()
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:3000/payment-success")
                .setCancelUrl("http://localhost:3000/payment-cancelled")
                .addLineItem(
                        SessionCreateParams.LineItem.builder()
                                .setQuantity(1L)
                                .setPriceData(
                                        SessionCreateParams.LineItem.PriceData.builder()
                                                .setCurrency("ron")
                                                .setUnitAmount((long) (total * 100))
                                                .setProductData(
                                                        SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                                .setName("Magazines Purchase")
                                                                .build()
                                                )
                                                .build()
                                )
                                .build()
                )
                .putMetadata("email", principal.getName())
                .putMetadata("digital", String.join(",", req.getDigitalMagazineIds()))
                .putMetadata("physical", String.join(",", req.getPhysicalMagazineIds()))
                .build();

        Session session = Session.create(params);

        return ResponseEntity.ok(Map.of("url", session.getUrl()));
    }

    @PostMapping("/create-subscription-session")
    public ResponseEntity<?> createSubscriptionSession(
            @RequestBody Map<String, String> req,
            Principal principal
    ) throws StripeException {

        Stripe.apiKey = stripeSecretKey;

        String planId = req.get("planId");
        String email = principal.getName();

        SubscriptionPlan plan = subscriptionPlanService.getPlanById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        SessionCreateParams params = SessionCreateParams.builder()
                .setMode(SessionCreateParams.Mode.SUBSCRIPTION)
                .setSuccessUrl("http://localhost:3000/payment-success")
                .setCancelUrl("http://localhost:3000/payment-cancelled")
                .addLineItem(
                        SessionCreateParams.LineItem.builder()
                                .setPrice(plan.getStripePriceId())
                                .setQuantity(1L)
                                .build()
                )
                .putMetadata("email", email)
                .putMetadata("planId", planId)
                .build();

        Session session = Session.create(params);

        return ResponseEntity.ok(Map.of("url", session.getUrl()));
    }

    @PostMapping("/cancel")
    public ResponseEntity<?> cancelSubscription(Principal principal) {
        String email = principal.getName();

        UserSubscription active = userSubscriptionService.getActiveSubscriptionByEmail(email);
        if (active == null) {
            return ResponseEntity.badRequest().body("No active subscription");
        }

        try {
            Stripe.apiKey = stripeSecretKey;

            Subscription subscription = Subscription.retrieve(active.getStripeSubscriptionId());
            subscription.cancel();

            userSubscriptionService.cancelActiveSubscription(email);
            userService.setRoleToUser(email);

            emailService.sendHtmlEmail(email,"Subscription cancelled - The Door", """
                        <h2>Abonamentul tău a fost anulat!</h2>
                        <p>Echipa The Door te asteapta sa te intorci la noi cand simti ca este momentul.</p>
                        """);

            return ResponseEntity.ok("Subscription cancelled");

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Stripe cancellation failed");
        }
    }

}

