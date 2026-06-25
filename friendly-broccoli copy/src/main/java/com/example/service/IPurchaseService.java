package com.example.service;

import com.example.dto.DigitalPurchaseRequest;
import com.example.dto.PhysicalPurchaseRequest;
import com.example.model.Purchase;
import com.example.model.Magazine;

import java.util.List;

public interface IPurchaseService {
    Purchase buyDigital(DigitalPurchaseRequest req, String userEmail);
    boolean canRead(String magazineId, String userEmail);
    Purchase buyPhysical(PhysicalPurchaseRequest req);
    List<Magazine> getMagazinesOwnedByUser(String userEmail);
    void markAsPurchased(String email, String digitalCsv, String physicalCsv);
}
