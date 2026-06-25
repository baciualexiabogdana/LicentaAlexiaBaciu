package com.example.dto;

import java.time.LocalDate;
import java.util.Date;

public class MagazineCrudRequest {
    private String title;
    private double price;
    private LocalDate date;
    private String cover;
    private String pdfUrl;
    private String description;

    public MagazineCrudRequest(String title, LocalDate date, double price, String cover, String pdfUrl, String description) {
        this.title = title;
        this.date = date;
        this.price = price;
        this.cover = cover;
        this.pdfUrl = pdfUrl;
        this.description = description;
    }

    public String getTitle() {        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public String getPdfUrl() {
        return pdfUrl;
    }

    public void setPdfUrl(String pdfUrl) {
        this.pdfUrl = pdfUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

