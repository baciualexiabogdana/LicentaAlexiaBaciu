package com.example.controller;

import com.example.dto.MagazineCrudRequest;
import com.example.model.Magazine;
import com.example.service.IMagazineService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/magazines")
public class MagazineController {

    private final IMagazineService magazineService;

    public MagazineController(IMagazineService magazineService) {
        this.magazineService = magazineService;
    }

    @GetMapping
    public ResponseEntity<List<Magazine>> getAllMagazines() {
        return ResponseEntity.ok(magazineService.getAllMagazines());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Magazine> getMagazineById(@PathVariable String id) {
        return ResponseEntity.ok(magazineService.getMagazineById(id));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Magazine> createMagazine(@RequestBody MagazineCrudRequest dto) {

        Magazine magazine = new Magazine();
        magazine.setTitle(dto.getTitle());
        magazine.setPrice(dto.getPrice());
        magazine.setDate(dto.getDate());
        magazine.setCover(dto.getCover());
        magazine.setPdfUrl(dto.getPdfUrl());
        magazine.setDescription(dto.getDescription());

        return ResponseEntity.ok(magazineService.createMagazine(magazine));
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Magazine> updateMagazine(@PathVariable String id,
                                                   @RequestBody MagazineCrudRequest dto) {

        Magazine updated = new Magazine();
        updated.setTitle(dto.getTitle());
        updated.setPrice(dto.getPrice());
        updated.setDate(dto.getDate());
        updated.setCover(dto.getCover());
        updated.setPdfUrl(dto.getPdfUrl());
        updated.setDescription(dto.getDescription());

        return ResponseEntity.ok(magazineService.updateMagazine(id, updated));
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Void> deleteMagazine(@PathVariable String id) {
        magazineService.deleteMagazine(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/latest")
    public ResponseEntity<Magazine> getLatestMagazine() {
        return ResponseEntity.ok(magazineService.getLatestMagazine());
    }
}
