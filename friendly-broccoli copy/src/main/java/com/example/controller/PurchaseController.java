package com.example.controller;

import com.example.dto.CheckoutRequest;

import com.example.model.Magazine;
import com.example.service.PurchaseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/buy")
@CrossOrigin(origins = "http://localhost:3000")
public class PurchaseController {

    private final PurchaseService purchaseService;

    public PurchaseController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @PostMapping("/checkout")
    public ResponseEntity<?> checkout(@RequestBody CheckoutRequest req, Principal principal) {
        return ResponseEntity.ok(purchaseService.checkout(req, principal.getName()));
    }

    @GetMapping("/{magazineId}/read")
    public ResponseEntity<?> readMagazine(@PathVariable String magazineId, Principal principal) {
        if (!purchaseService.canRead(magazineId, principal.getName())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No access");
        }
        return ResponseEntity.ok("Access granted");
    }

    @GetMapping("/my-magazines")
    public ResponseEntity<List<Magazine>> getMyMagazines(Principal principal) {
        String email = principal.getName();
        List<Magazine> magazines = purchaseService.getMagazinesOwnedByUser(email);
        return ResponseEntity.ok(magazines);
    }
}

