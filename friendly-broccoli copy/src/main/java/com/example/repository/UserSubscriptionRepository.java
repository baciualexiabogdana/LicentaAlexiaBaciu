package com.example.repository;

import com.example.model.UserSubscription;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UserSubscriptionRepository extends MongoRepository<UserSubscription,String> {
    Optional<UserSubscription> findByUserEmailAndStatus(String email, String status);
    List<UserSubscription> findByUserEmail(String email);
    boolean existsByStripeSubscriptionId(String stripeSubscriptionId);
}
