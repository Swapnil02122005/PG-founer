package com.pgfinder.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Favorite Entity - Stores saved/favorite PGs for students
 * 
 * Allows students to bookmark PGs for later reference.
 */
@Entity
@Table(name = "favorites", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id", "pg_id"})
})
public class Favorite {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pg_id", nullable = false)
    private PgListing pgListing;
    
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    // Constructors
    public Favorite() {}
    
    public Favorite(User user, PgListing pgListing) {
        this.user = user;
        this.pgListing = pgListing;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public PgListing getPgListing() {
        return pgListing;
    }
    
    public void setPgListing(PgListing pgListing) {
        this.pgListing = pgListing;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
