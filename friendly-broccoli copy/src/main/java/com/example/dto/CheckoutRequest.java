package com.example.dto;

import java.util.List;

public class CheckoutRequest {

    private List<String> digitalMagazineIds;
    private List<String> physicalMagazineIds;
    private ShippingAddress shippingAddress;
    private double total;
    private String paymentToken;

    public List<String> getDigitalMagazineIds() { return digitalMagazineIds; }
    public void setDigitalMagazineIds(List<String> digitalMagazineIds) { this.digitalMagazineIds = digitalMagazineIds; }

    public List<String> getPhysicalMagazineIds() { return physicalMagazineIds; }
    public void setPhysicalMagazineIds(List<String> physicalMagazineIds) { this.physicalMagazineIds = physicalMagazineIds; }

    public ShippingAddress getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(ShippingAddress shippingAddress) { this.shippingAddress = shippingAddress; }

    public String getPaymentToken() { return paymentToken; }
    public void setPaymentToken(String paymentToken) { this.paymentToken = paymentToken; }

    public double getTotal() {
        return total;
    }
    public void setTotal(double total) {
        this.total = total;
    }

}
