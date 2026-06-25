package com.example.service;

import com.example.model.SubscriptionPlan;
import com.example.model.UserSubscription;

import java.util.List;

public interface IUserSubscriptionService {
    UserSubscription createSubscriptionForUser(String email, SubscriptionPlan plan, String stripeSubscriptionId);

    UserSubscription getActiveSubscriptionByEmail(String email);

    boolean isSubscriptionExpired(String email);

    List<UserSubscription> getSubscriptionsByEmail(String email);

    void expireActiveSubscription(String email);

    boolean cancelActiveSubscription(String email);

    boolean existsByStripeSubscriptionId(String stripeSubscriptionId);
}
