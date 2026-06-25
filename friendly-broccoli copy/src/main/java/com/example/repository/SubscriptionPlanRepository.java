package com.example.repository;

import com.example.model.SubscriptionPlan;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SubscriptionPlanRepository extends MongoRepository<SubscriptionPlan,String> {
}
