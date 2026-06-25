package com.example.controller;

import com.example.model.Magazine;
import com.example.service.MagazineService;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.security.Principal;

@RestController
@RequestMapping("/api/read")
@CrossOrigin(origins = "http://localhost:3000")
public class ReadMagazineController {
    private final MagazineService magazineService;

    public ReadMagazineController(MagazineService magazineService) {
        this.magazineService = magazineService;
    }

    @GetMapping("/{id}/pages")
    public ResponseEntity<?> getPageCount(@PathVariable String id, Principal principal) throws IOException {

        Magazine mag = magazineService.getMagazineById(id);
        String fileName = mag.getPdfUrl();

        File pdfFile = new File("src/main/resources/magazines/" + fileName);
        PDDocument document = PDDocument.load(pdfFile);
        int pages = document.getNumberOfPages();
        document.close();

        return ResponseEntity.ok(pages);
    }

    @GetMapping("/{id}/page/{page}")
    public ResponseEntity<?> getPage(
            @PathVariable String id,
            @PathVariable int page
    ) throws IOException {
        Magazine mag = magazineService.getMagazineById(id);
        String fileName = mag.getPdfUrl();

        File pdfFile = new File("src/main/resources/magazines/" + fileName);

        PDDocument document = PDDocument.load(pdfFile);
        PDFRenderer renderer = new PDFRenderer(document);

        BufferedImage image = renderer.renderImageWithDPI(page - 1, 150);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, "jpg", baos);

        document.close();

        return ResponseEntity.ok()
                .header("Content-Type", "image/jpeg")
                .body(baos.toByteArray());
    }
}
