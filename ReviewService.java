package com.pgfinder.service;

import com.pgfinder.dto.ReviewBookingDto.*;
import com.pgfinder.model.PgListing;
import com.pgfinder.model.Review;
import com.pgfinder.model.User;
import com.pgfinder.repository.PgListingRepository;
import com.pgfinder.repository.ReviewRepository;
import com.pgfinder.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Review Service
 * 
 * Handles all business logic for reviews and ratings.
 */
@Service
public class ReviewService {
    
    @Autowired
    private ReviewRepository reviewRepository;
    
    @Autowired
    private PgListingRepository pgListingRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    /**
     * Create a new review
     */
    @Transactional
    public ReviewResponse createReview(CreateReviewRequest request, Long userId) {
        // Find user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Find PG listing
        PgListing pgListing = pgListingRepository.findById(request.getPgId())
                .orElseThrow(() -> new RuntimeException("PG listing not found"));
        
        // Check if user already reviewed this PG
        if (reviewRepository.existsByUserAndPgListing(user, pgListing)) {
            throw new RuntimeException("You have already reviewed this PG");
        }
        
        // Create review
        Review review = new Review();
        review.setUser(user);
        review.setPgListing(pgListing);
        review.setRating(request.getRating());
        review.setReviewText(request.getReviewText());
        review.setIsApproved(true);
        
        Review savedReview = reviewRepository.save(review);
        
        return convertToResponse(savedReview);
    }
    
    /**
     * Update an existing review
     */
    @Transactional
    public ReviewResponse updateReview(Long reviewId, CreateReviewRequest request, Long userId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));
        
        // Verify ownership
        if (!review.getUser().getId().equals(userId)) {
            throw new RuntimeException("You don't have permission to update this review");
        }
        
        review.setRating(request.getRating());
        review.setReviewText(request.getReviewText());
        
        Review updatedReview = reviewRepository.save(review);
        return convertToResponse(updatedReview);
    }
    
    /**
     * Delete a review
     */
    @Transactional
    public void deleteReview(Long reviewId, Long userId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));
        
        // Verify ownership
        if (!review.getUser().getId().equals(userId)) {
            throw new RuntimeException("You don't have permission to delete this review");
        }
        
        reviewRepository.delete(review);
    }
    
    /**
     * Get reviews for a PG listing
     */
    public List<ReviewResponse> getReviewsByPgId(Long pgId) {
        return reviewRepository.findByPgListingIdAndIsApprovedTrueOrderByCreatedAtDesc(pgId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Get reviews by user
     */
    public List<ReviewResponse> getReviewsByUserId(Long userId) {
        return reviewRepository.findByUserId(userId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Get average rating for a PG
     */
    public Double getAverageRating(Long pgId) {
        Double avgRating = reviewRepository.calculateAverageRating(pgId);
        return avgRating != null ? avgRating : 0.0;
    }
    
    /**
     * Get review count for a PG
     */
    public long getReviewCount(Long pgId) {
        return reviewRepository.countByPgListingIdAndIsApprovedTrue(pgId);
    }
    
    /**
     * Convert entity to response DTO
     */
    private ReviewResponse convertToResponse(Review review) {
        ReviewResponse response = new ReviewResponse();
        response.setId(review.getId());
        response.setPgId(review.getPgListing().getId());
        response.setPgName(review.getPgListing().getPgName());
        response.setUserId(review.getUser().getId());
        response.setUserName(review.getUser().getFullName());
        response.setUserImage(review.getUser().getProfileImage());
        response.setRating(review.getRating());
        response.setReviewText(review.getReviewText());
        response.setCreatedAt(review.getCreatedAt());
        return response;
    }
}
