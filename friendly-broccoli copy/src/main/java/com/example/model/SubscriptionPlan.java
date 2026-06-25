package com.example.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "subscription_plans")
public class SubscriptionPlan {

    @Id
    private String id;
    private String name;
    private String description;
    private int durationInDays;
    private double price;
    private String stripePriceId;

    public SubscriptionPlan() {}

    public SubscriptionPlan(String name, String description, int durationInDays, double price, String stripePriceId) {
        this.name = name;
        this.description = description;
        this.durationInDays = durationInDays;
        this.price = price;
        this.stripePriceId = stripePriceId;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getDurationInDays() { return durationInDays; }
    public void setDurationInDays(int durationInDays) { this.durationInDays = durationInDays; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStripePriceId() {
        return stripePriceId;
    }

    public void setStripePriceId(String stripePriceId) {
        this.stripePriceId = stripePriceId;
    }

    @Override
    public String toString() {
        return "SubscriptionPlan{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", durationInDays=" + durationInDays +
                ", price=" + price +
                ", stripePriceID='" + stripePriceId + '\'' +
                '}';
    }
}
