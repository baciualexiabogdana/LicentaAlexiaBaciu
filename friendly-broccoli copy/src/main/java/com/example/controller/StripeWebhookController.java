package com.example.controller;

import com.example.model.SubscriptionPlan;
import com.example.service.*;
import com.stripe.exception.EventDataObjectDeserializationException;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.Event;
import com.stripe.model.checkout.Session;
import com.stripe.net.Webhook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api/payments")
public class StripeWebhookController {
    @Value("${stripe.webhook.secret}")
    private String webhookSecret;

    private final PurchaseService purchaseService;
    private final EmailService emailService;
    private final UserSubscriptionService userSubscriptionService;
    private final SubscriptionPlanService subscriptionPlanService;
    private final UserService userService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public StripeWebhookController(PurchaseService purchaseService, EmailService emailService, UserSubscriptionService userSubscriptionService, SubscriptionPlanService subscriptionPlanService, UserService userService) {
        this.purchaseService = purchaseService;
        this.emailService = emailService;
        this.userSubscriptionService = userSubscriptionService;
        this.subscriptionPlanService = subscriptionPlanService;
        this.userService = userService;
    }

    @PostMapping("/webhook")
    public ResponseEntity<String> handleStripeWebhook(
            @RequestBody String payload,
            @RequestHeader("Stripe-Signature") String sigHeader
    ) throws EventDataObjectDeserializationException {

        Event event;

        try {
            event = Webhook.constructEvent(payload, sigHeader, webhookSecret);
        } catch (SignatureVerificationException e) {
            return ResponseEntity.badRequest().body("Invalid signature");
        }

        if ("checkout.session.completed".equals(event.getType())) {
            Session session = (Session) event.getDataObjectDeserializer().deserializeUnsafe();

            if ("subscription".equals(session.getMode())) {

                String email = session.getMetadata().get("email");
                String planId = session.getMetadata().get("planId");
                String stripeSubscriptionId = session.getSubscription();

                if (userSubscriptionService.existsByStripeSubscriptionId(stripeSubscriptionId)) {
                    return ResponseEntity.ok("Already processed");
                }

                userSubscriptionService.expireActiveSubscription(email);

                SubscriptionPlan plan = subscriptionPlanService.getPlanById(planId).get();

                userSubscriptionService.createSubscriptionForUser(
                        email,
                        plan,
                        stripeSubscriptionId
                );

                userService.upgradeToSubscriber(email);

                emailService.sendHtmlEmail(
                        email,
                        "Subscription Activated - The Door",
                        """
                        <h2>Abonamentul tău este activ!</h2>
                        <p>Mulțumim pentru încredere.</p>
                        <p>Ai acces complet la întreg conținutul.</p>
                        """
                );

                return ResponseEntity.ok("Subscription processed");
            }

            String email = session.getMetadata().get("email");
            String digital = session.getMetadata().get("digital");
            String physical = session.getMetadata().get("physical");

            purchaseService.markAsPurchased(email, digital, physical);
            String html = """
                <h2>Comanda ta a fost procesată!</h2>
                <p>Mulțumim pentru achiziție.</p>
                <p>Revistele au fost adăugate în contul tău.</p>
                <p>Le poți accesa digital pe profilul dumneavoastra din secțiunea  <strong>My Magazines</strong>.</p>
                <p>Iar daca ati optat si pentru revista in format fizic, colegii nostri va vor contacta ulterior cu detaliile despre livrare.</p>
                <br>
                <p>O zi frumoasă,<br><strong>The Door Team</strong></p>
            """;

            emailService.sendHtmlEmail(email, "Confirmare comanda - The Door", html);
        }

        return ResponseEntity.ok("OK");
    }
}
