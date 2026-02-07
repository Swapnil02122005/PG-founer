package com.pgfinder.dto;

import com.pgfinder.model.Booking.BookingStatus;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Review and Booking DTOs
 */
public class ReviewBookingDto {
    
    /**
     * Create Review Request DTO
     */
    public static class CreateReviewRequest {
        @NotNull(message = "PG ID is required")
        private Long pgId;
        
        @NotNull(message = "Rating is required")
        @Min(value = 1, message = "Rating must be at least 1")
        @Max(value = 5, message = "Rating cannot exceed 5")
        private Integer rating;
        
        private String reviewText;
        
        // Getters and Setters
        public Long getPgId() { return pgId; }
        public void setPgId(Long pgId) { this.pgId = pgId; }
        public Integer getRating() { return rating; }
        public void setRating(Integer rating) { this.rating = rating; }
        public String getReviewText() { return reviewText; }
        public void setReviewText(String reviewText) { this.reviewText = reviewText; }
    }
    
    /**
     * Review Response DTO
     */
    public static class ReviewResponse {
        private Long id;
        private Long pgId;
        private String pgName;
        private Long userId;
        private String userName;
        private String userImage;
        private Integer rating;
        private String reviewText;
        private LocalDateTime createdAt;
        
        // Getters and Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public Long getPgId() { return pgId; }
        public void setPgId(Long pgId) { this.pgId = pgId; }
        public String getPgName() { return pgName; }
        public void setPgName(String pgName) { this.pgName = pgName; }
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public String getUserName() { return userName; }
        public void setUserName(String userName) { this.userName = userName; }
        public String getUserImage() { return userImage; }
        public void setUserImage(String userImage) { this.userImage = userImage; }
        public Integer getRating() { return rating; }
        public void setRating(Integer rating) { this.rating = rating; }
        public String getReviewText() { return reviewText; }
        public void setReviewText(String reviewText) { this.reviewText = reviewText; }
        public LocalDateTime getCreatedAt() { return createdAt; }
        public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    }
    
    /**
     * Create Booking Request DTO
     */
    public static class CreateBookingRequest {
        @NotNull(message = "PG ID is required")
        private Long pgId;
        
        private LocalDate moveInDate;
        private String message;
        
        // Getters and Setters
        public Long getPgId() { return pgId; }
        public void setPgId(Long pgId) { this.pgId = pgId; }
        public LocalDate getMoveInDate() { return moveInDate; }
        public void setMoveInDate(LocalDate moveInDate) { this.moveInDate = moveInDate; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
    
    /**
     * Update Booking Status Request DTO
     */
    public static class UpdateBookingStatusRequest {
        @NotNull(message = "Status is required")
        private BookingStatus status;
        
        private String ownerResponse;
        
        // Getters and Setters
        public BookingStatus getStatus() { return status; }
        public void setStatus(BookingStatus status) { this.status = status; }
        public String getOwnerResponse() { return ownerResponse; }
        public void setOwnerResponse(String ownerResponse) { this.ownerResponse = ownerResponse; }
    }
    
    /**
     * Booking Response DTO
     */
    public static class BookingResponse {
        private Long id;
        private Long pgId;
        private String pgName;
        private String pgAddress;
        private Long studentId;
        private String studentName;
        private String studentEmail;
        private String studentMobile;
        private Long ownerId;
        private String ownerName;
        private LocalDate bookingDate;
        private LocalDate moveInDate;
        private BookingStatus status;
        private String message;
        private String ownerResponse;
        private LocalDateTime createdAt;
        
        // Getters and Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public Long getPgId() { return pgId; }
        public void setPgId(Long pgId) { this.pgId = pgId; }
        public String getPgName() { return pgName; }
        public void setPgName(String pgName) { this.pgName = pgName; }
        public String getPgAddress() { return pgAddress; }
        public void setPgAddress(String pgAddress) { this.pgAddress = pgAddress; }
        public Long getStudentId() { return studentId; }
        public void setStudentId(Long studentId) { this.studentId = studentId; }
        public String getStudentName() { return studentName; }
        public void setStudentName(String studentName) { this.studentName = studentName; }
        public String getStudentEmail() { return studentEmail; }
        public void setStudentEmail(String studentEmail) { this.studentEmail = studentEmail; }
        public String getStudentMobile() { return studentMobile; }
        public void setStudentMobile(String studentMobile) { this.studentMobile = studentMobile; }
        public Long getOwnerId() { return ownerId; }
        public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
        public String getOwnerName() { return ownerName; }
        public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
        public LocalDate getBookingDate() { return bookingDate; }
        public void setBookingDate(LocalDate bookingDate) { this.bookingDate = bookingDate; }
        public LocalDate getMoveInDate() { return moveInDate; }
        public void setMoveInDate(LocalDate moveInDate) { this.moveInDate = moveInDate; }
        public BookingStatus getStatus() { return status; }
        public void setStatus(BookingStatus status) { this.status = status; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
        public String getOwnerResponse() { return ownerResponse; }
        public void setOwnerResponse(String ownerResponse) { this.ownerResponse = ownerResponse; }
        public LocalDateTime getCreatedAt() { return createdAt; }
        public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    }
}
