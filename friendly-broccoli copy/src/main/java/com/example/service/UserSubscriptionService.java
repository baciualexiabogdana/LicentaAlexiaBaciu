package com.example.service;

import com.example.model.SubscriptionPlan;
import com.example.model.UserSubscription;
import com.example.repository.UserSubscriptionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class UserSubscriptionService implements IUserSubscriptionService {
    private final UserSubscriptionRepository userSubscriptionRepository;

    public UserSubscriptionService(UserSubscriptionRepository userSubscriptionRepository) {
        this.userSubscriptionRepository = userSubscriptionRepository;
    }

    @Override
    public UserSubscription createSubscriptionForUser(String email, SubscriptionPlan plan, String stripeSubscriptionId) {
        LocalDate start = LocalDate.now();
        LocalDate end = start.plusDays(plan.getDurationInDays());
        UserSubscription subscription = new UserSubscription(email, plan.getId(), start, end, "ACTIVE", stripeSubscriptionId);
        return userSubscriptionRepository.save(subscription);
    }

    @Override
    public UserSubscription getActiveSubscriptionByEmail(String email) {
        return userSubscriptionRepository.findByUserEmailAndStatus(email, "ACTIVE").orElse(null);
    }

    @Override
    public boolean isSubscriptionExpired(String email) {
        UserSubscription sub = getActiveSubscriptionByEmail(email);
        if (sub == null) return true;
        return sub.getEndDate().isBefore(LocalDate.now());
    }

    @Override
    public List<UserSubscription> getSubscriptionsByEmail(String email) {
        return userSubscriptionRepository.findByUserEmail(email);
    }

    @Override
    public void expireActiveSubscription(String email) {
        UserSubscription active = getActiveSubscriptionByEmail(email);
        if (active != null) {
            active.setStatus("EXPIRED");
            userSubscriptionRepository.save(active);
        }
    }

    @Override
    public boolean existsByStripeSubscriptionId(String stripeSubscriptionId) {
        return userSubscriptionRepository.existsByStripeSubscriptionId(stripeSubscriptionId);
    }

    @Override
    public boolean cancelActiveSubscription(String email) {
        UserSubscription active = getActiveSubscriptionByEmail(email);

        if (active == null) {
            return false;
        }

        active.setStatus("CANCELLED");
        userSubscriptionRepository.save(active);

        return true;
    }
}
