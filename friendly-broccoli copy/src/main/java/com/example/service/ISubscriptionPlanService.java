package com.example.service;

import com.example.model.SubscriptionPlan;

import java.util.List;
import java.util.Optional;

public interface ISubscriptionPlanService {
    List<SubscriptionPlan> getAllPlans();
    Optional<SubscriptionPlan> getPlanById(String id);
}
