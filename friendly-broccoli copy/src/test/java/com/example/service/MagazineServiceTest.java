package com.example.service;

import com.example.model.Magazine;
import com.example.repository.MagazineRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MagazineServiceTest {

    @Mock
    private MagazineRepository magazineRepository;

    @InjectMocks
    private MagazineService magazineService;

    @Test
    void getAllMagazines_shouldReturnList() {
        List<Magazine> magazines = List.of(new Magazine(), new Magazine());

        when(magazineRepository.findAll()).thenReturn(magazines);

        List<Magazine> result = magazineService.getAllMagazines();

        assertEquals(2, result.size());
        verify(magazineRepository).findAll();
    }

    @Test
    void getMagazineById_shouldReturnMagazine() {
        Magazine mag = new Magazine();
        mag.setId("123");

        when(magazineRepository.findById("123")).thenReturn(Optional.of(mag));

        Magazine result = magazineService.getMagazineById("123");

        assertEquals("123", result.getId());
    }

    @Test
    void getMagazineById_shouldThrowException_whenNotFound() {
        when(magazineRepository.findById("123")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> magazineService.getMagazineById("123"));
    }

    @Test
    void createMagazine_shouldSaveMagazine() {
        Magazine mag = new Magazine();
        mag.setTitle("Test");

        when(magazineRepository.save(mag)).thenReturn(mag);

        Magazine result = magazineService.createMagazine(mag);

        assertEquals("Test", result.getTitle());
        verify(magazineRepository).save(mag);
    }

    @Test
    void updateMagazine_shouldUpdateFields() {
        Magazine existing = new Magazine();
        existing.setId("1");
        existing.setTitle("Old");
        existing.setPrice(10.0);

        Magazine updated = new Magazine();
        updated.setTitle("New");
        updated.setPrice(20.0);
        updated.setDate(LocalDate.now());
        updated.setCover("cover.png");
        updated.setPdfUrl("file.pdf");
        updated.setDescription("desc");

        when(magazineRepository.findById("1")).thenReturn(Optional.of(existing));
        when(magazineRepository.save(existing)).thenReturn(existing);

        Magazine result = magazineService.updateMagazine("1", updated);

        assertEquals("New", result.getTitle());
        assertEquals(20.0, result.getPrice());
        assertEquals("cover.png", result.getCover());
        assertEquals("file.pdf", result.getPdfUrl());
        assertEquals("desc", result.getDescription());

        verify(magazineRepository).save(existing);
    }

    @Test
    void deleteMagazine_shouldCallRepository() {
        magazineService.deleteMagazine("1");

        verify(magazineRepository).deleteById("1");
    }

    @Test
    void getLatestMagazine_shouldReturnLatest() {
        Magazine mag = new Magazine();
        mag.setTitle("Latest");

        when(magazineRepository.findTopByOrderByDateDesc())
                .thenReturn(Optional.of(mag));

        Magazine result = magazineService.getLatestMagazine();

        assertEquals("Latest", result.getTitle());
    }

    @Test
    void getLatestMagazine_shouldThrowException_whenEmpty() {
        when(magazineRepository.findTopByOrderByDateDesc())
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> magazineService.getLatestMagazine());
    }
}
