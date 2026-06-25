package com.example.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Document(collection = "purchases")
public class Purchase {

    @Id
    private String id;
    private String userEmail;
    private Date purchaseDate;
    private String transactionId;
    private double amount;
    private List<String> magazineIds;
    private boolean digital;

    public Purchase(String userEmail, Date purchaseDate,
                    String transactionId, double amount, List<String> magazineIds, boolean digital) {
        this.userEmail = userEmail;
        this.purchaseDate = purchaseDate;
        this.transactionId = transactionId;
        this.amount = amount;
        this.magazineIds = magazineIds;
        this.digital = digital;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public Date getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(Date purchaseDate) { this.purchaseDate = purchaseDate; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public List<String> getMagazineIds() {
        return magazineIds;
    }

    public void setMagazineIds(List<String> magazineIds) {
        this.magazineIds = magazineIds;
    }

    public boolean isDigital() {
        return digital;
    }

    public void setDigital(boolean digital) {
        this.digital = digital;
    }

    @Override
    public String toString() {
        return "Purchase{" +
                "id='" + id + '\'' +
                ", userEmail='" + userEmail + '\'' +
                ", purchaseDate=" + purchaseDate +
                ", transactionId='" + transactionId + '\'' +
                ", amount=" + amount +
                ", magazineIds=" + magazineIds +
                ", digital=" + digital +
                '}';
    }
}
