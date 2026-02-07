package com.pgfinder.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

/**
 * PgListing Entity - Represents a PG Accommodation Listing
 * 
 * This entity maps to the 'pg_listings' table in the database.
 * It stores all information about a PG including location, pricing, and facilities.
 */
@Entity
@Table(name = "pg_listings")
public class PgListing {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // Reference to the PG owner
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;
    
    // PG Name
    @NotBlank(message = "PG name is required")
    @Column(name = "pg_name", nullable = false, length = 150)
    private String pgName;
    
    // Description
    @Column(columnDefinition = "TEXT")
    private String description;
    
    // Location details
    @NotBlank(message = "Address is required")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String address;
    
    @NotBlank(message = "City is required")
    @Column(nullable = false, length = 50)
    private String city;
    
    @NotBlank(message = "Area is required")
    @Column(nullable = false, length = 100)
    private String area;
    
    @NotBlank(message = "State is required")
    @Column(nullable = false, length = 50)
    private String state;
    
    @Column(length = 10)
    private String pincode;
    
    // Geo coordinates for map
    @Column(precision = 10, scale = 8)
    private BigDecimal latitude;
    
    @Column(precision = 11, scale = 8)
    private BigDecimal longitude;
    
    // Room details
    @Min(value = 0, message = "Total rooms cannot be negative")
    @Column(name = "total_rooms")
    private Integer totalRooms = 0;
    
    @Min(value = 0, message = "Available rooms cannot be negative")
    @Column(name = "available_rooms")
    private Integer availableRooms = 0;
    
    // Pricing
    @NotNull(message = "Price per month is required")
    @DecimalMin(value = "0.0", message = "Price must be positive")
    @Column(name = "price_per_month", nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerMonth;
    
    @Column(name = "security_deposit", precision = 10, scale = 2)
    private BigDecimal securityDeposit;
    
    // Food options
    @Column(name = "food_included")
    private Boolean foodIncluded = false;
    
    @Column(name = "food_price_per_month", precision = 10, scale = 2)
    private BigDecimal foodPricePerMonth;
    
    // PG Type (Male/Female/Coed)
    @Enumerated(EnumType.STRING)
    @Column(name = "pg_type", nullable = false)
    private PgType pgType = PgType.COED;
    
    // Room Type
    @Enumerated(EnumType.STRING)
    @Column(name = "room_type")
    private RoomType roomType = RoomType.SINGLE;
    
    // Status flags
    @Column(name = "is_approved")
    private Boolean isApproved = false;
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    // Rating information (updated by triggers)
    @Column(name = "average_rating", precision = 2, scale = 1)
    private BigDecimal averageRating = BigDecimal.ZERO;
    
    @Column(name = "total_reviews")
    private Integer totalReviews = 0;
    
    // Timestamps
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Relationships
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "pg_facilities",
        joinColumns = @JoinColumn(name = "pg_id"),
        inverseJoinColumns = @JoinColumn(name = "facility_id")
    )
    private Set<Facility> facilities;
    
    @OneToMany(mappedBy = "pgListing", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PgImage> images;
    
    @OneToMany(mappedBy = "pgListing", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Review> reviews;
    
    @OneToMany(mappedBy = "pgListing", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Booking> bookings;
    
    // Enums
    public enum PgType {
        MALE, FEMALE, COED
    }
    
    public enum RoomType {
        SINGLE, DOUBLE, TRIPLE, DORMITORY
    }
    
    // Lifecycle callbacks
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    // Default constructor
    public PgListing() {}
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public User getOwner() {
        return owner;
    }
    
    public void setOwner(User owner) {
        this.owner = owner;
    }
    
    public String getPgName() {
        return pgName;
    }
    
    public void setPgName(String pgName) {
        this.pgName = pgName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getArea() {
        return area;
    }
    
    public void setArea(String area) {
        this.area = area;
    }
    
    public String getState() {
        return state;
    }
    
    public void setState(String state) {
        this.state = state;
    }
    
    public String getPincode() {
        return pincode;
    }
    
    public void setPincode(String pincode) {
        this.pincode = pincode;
    }
    
    public BigDecimal getLatitude() {
        return latitude;
    }
    
    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }
    
    public BigDecimal getLongitude() {
        return longitude;
    }
    
    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }
    
    public Integer getTotalRooms() {
        return totalRooms;
    }
    
    public void setTotalRooms(Integer totalRooms) {
        this.totalRooms = totalRooms;
    }
    
    public Integer getAvailableRooms() {
        return availableRooms;
    }
    
    public void setAvailableRooms(Integer availableRooms) {
        this.availableRooms = availableRooms;
    }
    
    public BigDecimal getPricePerMonth() {
        return pricePerMonth;
    }
    
    public void setPricePerMonth(BigDecimal pricePerMonth) {
        this.pricePerMonth = pricePerMonth;
    }
    
    public BigDecimal getSecurityDeposit() {
        return securityDeposit;
    }
    
    public void setSecurityDeposit(BigDecimal securityDeposit) {
        this.securityDeposit = securityDeposit;
    }
    
    public Boolean getFoodIncluded() {
        return foodIncluded;
    }
    
    public void setFoodIncluded(Boolean foodIncluded) {
        this.foodIncluded = foodIncluded;
    }
    
    public BigDecimal getFoodPricePerMonth() {
        return foodPricePerMonth;
    }
    
    public void setFoodPricePerMonth(BigDecimal foodPricePerMonth) {
        this.foodPricePerMonth = foodPricePerMonth;
    }
    
    public PgType getPgType() {
        return pgType;
    }
    
    public void setPgType(PgType pgType) {
        this.pgType = pgType;
    }
    
    public RoomType getRoomType() {
        return roomType;
    }
    
    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }
    
    public Boolean getIsApproved() {
        return isApproved;
    }
    
    public void setIsApproved(Boolean isApproved) {
        this.isApproved = isApproved;
    }
    
    public Boolean getIsActive() {
        return isActive;
    }
    
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
    
    public BigDecimal getAverageRating() {
        return averageRating;
    }
    
    public void setAverageRating(BigDecimal averageRating) {
        this.averageRating = averageRating;
    }
    
    public Integer getTotalReviews() {
        return totalReviews;
    }
    
    public void setTotalReviews(Integer totalReviews) {
        this.totalReviews = totalReviews;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public Set<Facility> getFacilities() {
        return facilities;
    }
    
    public void setFacilities(Set<Facility> facilities) {
        this.facilities = facilities;
    }
    
    public List<PgImage> getImages() {
        return images;
    }
    
    public void setImages(List<PgImage> images) {
        this.images = images;
    }
    
    public List<Review> getReviews() {
        return reviews;
    }
    
    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }
    
    public List<Booking> getBookings() {
        return bookings;
    }
    
    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }
}
