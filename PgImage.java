package com.pgfinder.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * PgImage Entity - Stores images for PG listings
 * 
 * Each PG can have multiple images, with one marked as primary.
 */
@Entity
@Table(name = "pg_images")
public class PgImage {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pg_id", nullable = false)
    private PgListing pgListing;
    
    @Column(name = "image_url", nullable = false, length = 255)
    private String imageUrl;
    
    @Column(name = "is_primary")
    private Boolean isPrimary = false;
    
    @Column(length = 255)
    private String caption;
    
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    // Constructors
    public PgImage() {}
    
    public PgImage(PgListing pgListing, String imageUrl, Boolean isPrimary) {
        this.pgListing = pgListing;
        this.imageUrl = imageUrl;
        this.isPrimary = isPrimary;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public PgListing getPgListing() {
        return pgListing;
    }
    
    public void setPgListing(PgListing pgListing) {
        this.pgListing = pgListing;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public Boolean getIsPrimary() {
        return isPrimary;
    }
    
    public void setIsPrimary(Boolean isPrimary) {
        this.isPrimary = isPrimary;
    }
    
    public String getCaption() {
        return caption;
    }
    
    public void setCaption(String caption) {
        this.caption = caption;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
