package com.example.repository;


import com.example.model.Magazine;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface MagazineRepository extends MongoRepository<Magazine,String> {
    Optional<Magazine> findTopByOrderByDateDesc();
}
