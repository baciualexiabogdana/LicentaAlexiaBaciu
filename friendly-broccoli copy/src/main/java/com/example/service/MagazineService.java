package com.example.service;

import com.example.model.Magazine;
import com.example.repository.MagazineRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MagazineService implements IMagazineService {
    private final MagazineRepository magazineRepository;

    public MagazineService(MagazineRepository magazineRepository) {
        this.magazineRepository = magazineRepository;
    }

    public List<Magazine> getAllMagazines() {
        return magazineRepository.findAll();
    }

    public Magazine getMagazineById(String id) {
        return magazineRepository.findById(id).orElseThrow(() -> new RuntimeException("Magazine not found"));
    }

    public Magazine createMagazine(Magazine magazine) {
        return magazineRepository.save(magazine);
    }

    public Magazine updateMagazine(String id, Magazine updated) {
        Magazine magazine = getMagazineById(id);
        magazine.setTitle(updated.getTitle());
        magazine.setPrice(updated.getPrice());
        magazine.setDate(updated.getDate());
        magazine.setCover(updated.getCover());
        magazine.setPdfUrl(updated.getPdfUrl());
        magazine.setDescription(updated.getDescription());
        return magazineRepository.save(magazine);
    }

    public void deleteMagazine(String id) {
        magazineRepository.deleteById(id);
    }

    public Magazine getLatestMagazine() {
        return magazineRepository.findTopByOrderByDateDesc()
                .orElseThrow(() -> new RuntimeException("No magazines found"));
    }

}
