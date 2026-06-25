package com.example.dto;

import java.time.LocalDate;

public class SubscriptionResponse {
    private String planName;
    private double planPrice;
    private LocalDate endDate;
    private String status;

    public SubscriptionResponse(String planName, double planPrice, LocalDate endDate, String status) {
        this.planName = planName;
        this.planPrice = planPrice;
        this.endDate = endDate;
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public double getPlanPrice() {
        return planPrice;
    }

    public void setPlanPrice(double planPrice) {
        this.planPrice = planPrice;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }
}
