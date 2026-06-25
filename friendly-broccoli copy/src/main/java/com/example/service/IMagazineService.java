package com.example.service;

import com.example.model.Magazine;

import java.util.List;

public interface IMagazineService {
    List<Magazine> getAllMagazines();

    Magazine getMagazineById(String id);

    Magazine createMagazine(Magazine magazine);

    Magazine updateMagazine(String id, Magazine updated);

    void deleteMagazine(String id);
    Magazine getLatestMagazine();

}
