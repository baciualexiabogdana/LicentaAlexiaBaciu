package com.example.dto;

import java.util.List;

public class PhysicalPurchaseRequest {
    private List<String> magazineIds;
    private double amount;
    private String customerName;
    private String address;
    private String phone;

    public PhysicalPurchaseRequest(List<String> magazineIds, double amount, String customerName, String address, String phone) {
        this.magazineIds = magazineIds;
        this.amount = amount;
        this.customerName = customerName;
        this.address = address;
        this.phone = phone;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<String> getMagazineIds() {
        return magazineIds;
    }

    public void setMagazineIds(List<String> magazineIds) {
        this.magazineIds = magazineIds;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
