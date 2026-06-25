package com.example.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "user_subscriptions")
public class UserSubscription {

    @Id
    private String id;
    private String userEmail;
    private String planId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    private String stripeSubscriptionId;

    public UserSubscription() {}

    public UserSubscription(String userEmail, String planId,
                            LocalDate startDate, LocalDate endDate, String status, String stripeSubscriptionId) {
        this.userEmail = userEmail;
        this.planId = planId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.stripeSubscriptionId = stripeSubscriptionId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getPlanId() {
        return planId;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getStripeSubscriptionId() {
        return stripeSubscriptionId;
    }

    public void setStripeSubscriptionId(String stripeSubscriptionId) {
        this.stripeSubscriptionId = stripeSubscriptionId;
    }

    @Override
    public String toString() {
        return "UserSubscription{" +
                "id='" + id + '\'' +
                ", userEmail='" + userEmail + '\'' +
                ", planId='" + planId + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", status='" + status + '\'' +
                ", stripeSubscriptionId='" + stripeSubscriptionId + '\'' +
                '}';
    }
}
