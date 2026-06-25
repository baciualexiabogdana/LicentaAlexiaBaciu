package com.example.dto;

public class CheckoutResponse {
    private String status;
    private String transactionId;

    public CheckoutResponse(String status, String transactionId) {
        this.status = status;
        this.transactionId = transactionId;
    }

    public String getStatus() { return status; }
    public String getTransactionId() { return transactionId; }
}
