package com.example.lab07_673380067_2_sec2.model;


import jakarta.persistence.*;
import java.time.*;

@Entity
@Table(name = "games")

public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String title;
    private String genre;
    private String platform;
    private double rating;
    private LocalDate releaseDate;
    private double price;
    private String discountType;
    @Transient
    private Double finalPrice;

    public Game() {
    }

    public Game(String title, String genre, String platform, double rating, LocalDate releaseDate, double price,
            String discountType) {
        this.title = title;
        this.genre = genre;
        this.platform = platform;
        this.rating = rating;
        this.releaseDate = releaseDate;
        this.price = price;
        this.discountType = discountType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDiscountType() {
        return discountType;
    }

    public void setDiscountType(String discountType) {
        this.discountType = discountType;
    }
    
    public Double getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(Double finalPrice) {
        this.finalPrice = finalPrice;
    }

    // ใช้สำหรับแสดงชื่อโปรโมชั่นใน list.html
    public String getDiscountName() {

        if (discountType == null) {
            return "ราคาปกติ";
        }

        if ("STUDENT".equalsIgnoreCase(discountType)) {
            return "ส่วนลดนักศึกษา (10%)";
        }

        if ("SEASONAL".equalsIgnoreCase(discountType)) {
            return "ส่วนลดเทศกาล (20%)";
        }

        return "ราคาปกติ (0%)";
    }
    

}
