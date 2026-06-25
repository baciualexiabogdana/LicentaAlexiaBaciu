package com.example.repository;

import com.example.model.Purchase;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PurchaseRepository extends MongoRepository<Purchase, String> {

    boolean existsByUserEmailAndMagazineIdsContaining(String userEmail, String magazineId);

    List<Purchase> findByUserEmail(String userEmail);
}
