package com.example.dto;

import java.util.List;

public class DigitalPurchaseRequest {
    private List<String> magazineIds;

    public DigitalPurchaseRequest(List<String> magazineIds) {
        this.magazineIds = magazineIds;
    }

    public List<String> getMagazineIds() {
        return magazineIds;
    }

    public void setMagazineIds(List<String> magazineIds) {
        this.magazineIds = magazineIds;
    }
}
