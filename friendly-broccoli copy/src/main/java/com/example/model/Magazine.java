package com.example.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "magazines")
public class Magazine {

    @Id
    private String id;
    private String title;
    private double price;
    private LocalDate date;
    private String cover;
    private String pdfUrl;
    private String description;

    public Magazine() {}

    public Magazine(String title, double price, LocalDate date,
                    String cover, String pdfUrl, String description) {
        this.title = title;
        this.price = price;
        this.date = date;
        this.cover = cover;
        this.pdfUrl = pdfUrl;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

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

    @Override
    public String toString() {
        return "Magazine{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", price=" + price +
                ", date=" + date +
                ", cover='" + cover + '\'' +
                ", pdfUrl='" + pdfUrl + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
