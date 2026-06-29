package com.example.controller;

import com.example.dto.MagazineCrudRequest;
import com.example.model.Magazine;
import com.example.service.IMagazineService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

@WebFluxTest(MagazineController.class)
class MagazineControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private IMagazineService magazineService;

    @Test
    void getAllMagazines_shouldReturnList() {
        Magazine m = new Magazine();
        m.setId("1");
        m.setTitle("Test");
        m.setPrice(10.0);
        m.setDate(LocalDate.now());

        when(magazineService.getAllMagazines()).thenReturn(List.of(m));

        webTestClient.get()
                .uri("/api/magazines")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$[0].title").isEqualTo("Test");
    }

    @Test
    void getMagazineById_shouldReturnMagazine() {
        Magazine m = new Magazine();
        m.setId("1");
        m.setTitle("Test");

        when(magazineService.getMagazineById("1")).thenReturn(m);

        webTestClient.get()
                .uri("/api/magazines/1")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.title").isEqualTo("Test");
    }

    @Test
    void createMagazine_shouldReturnCreatedMagazine() {
        Magazine created = new Magazine();
        created.setId("1");
        created.setTitle("New Mag");

        when(magazineService.createMagazine(any(Magazine.class))).thenReturn(created);

        webTestClient.post()
                .uri("/api/magazines")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "title": "New Mag",
                          "price": 20.0,
                          "date": "2024-01-01",
                          "cover": "cover.jpg",
                          "pdfUrl": "file.pdf",
                          "description": "desc"
                        }
                        """)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.title").isEqualTo("New Mag");
    }

    @Test
    void updateMagazine_shouldReturnUpdatedMagazine() {
        Magazine updated = new Magazine();
        updated.setId("1");
        updated.setTitle("Updated");

        when(magazineService.updateMagazine(eq("1"), any(Magazine.class))).thenReturn(updated);

        webTestClient.put()
                .uri("/api/magazines/1")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "title": "Updated",
                          "price": 30.0,
                          "date": "2024-01-01",
                          "cover": "cover.jpg",
                          "pdfUrl": "file.pdf",
                          "description": "desc"
                        }
                        """)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.title").isEqualTo("Updated");
    }

    @Test
    void deleteMagazine_shouldReturn204() {
        doNothing().when(magazineService).deleteMagazine("1");

        webTestClient.delete()
                .uri("/api/magazines/1")
                .exchange()
                .expectStatus().isNoContent();
    }

    @Test
    void getLatestMagazine_shouldReturnMagazine() {
        Magazine m = new Magazine();
        m.setId("1");
        m.setTitle("Latest");

        when(magazineService.getLatestMagazine()).thenReturn(m);

        webTestClient.get()
                .uri("/api/magazines/latest")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.title").isEqualTo("Latest");
    }
}
