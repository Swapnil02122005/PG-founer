package com.pgfinder.controller;

import com.pgfinder.dto.ApiResponse;
import com.pgfinder.dto.ReviewBookingDto.*;
import com.pgfinder.model.User;
import com.pgfinder.service.AuthService;
import com.pgfinder.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Review Controller
 * 
 * Handles review and rating operations.
 * Base URL: /api/reviews
 */
@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
    
    @Autowired
    private ReviewService reviewService;
    
    @Autowired
    private AuthService authService;
    
    /**
     * Get reviews for a PG listing
     * GET /api/reviews/pg/{pgId}
     */
    @GetMapping("/pg/{pgId}")
    public ResponseEntity<ApiResponse<List<ReviewResponse>>> getReviewsByPgId(@PathVariable Long pgId) {
        List<ReviewResponse> reviews = reviewService.getReviewsByPgId(pgId);
        return ResponseEntity.ok(ApiResponse.success(reviews));
    }
    
    /**
     * Create a new review
     * POST /api/reviews
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ReviewResponse>> createReview(
            @Valid @RequestBody CreateReviewRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            User user = authService.getUserByEmail(userDetails.getUsername());
            ReviewResponse review = reviewService.createReview(request, user.getId());
            return ResponseEntity.ok(ApiResponse.success("Review submitted successfully", review));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Update a review
     * PUT /api/reviews/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ReviewResponse>> updateReview(
            @PathVariable Long id,
            @Valid @RequestBody CreateReviewRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            User user = authService.getUserByEmail(userDetails.getUsername());
            ReviewResponse review = reviewService.updateReview(id, request, user.getId());
            return ResponseEntity.ok(ApiResponse.success("Review updated successfully", review));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Delete a review
     * DELETE /api/reviews/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteReview(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            User user = authService.getUserByEmail(userDetails.getUsername());
            reviewService.deleteReview(id, user.getId());
            return ResponseEntity.ok(ApiResponse.success("Review deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Get user's reviews
     * GET /api/reviews/my-reviews
     */
    @GetMapping("/my-reviews")
    public ResponseEntity<ApiResponse<List<ReviewResponse>>> getMyReviews(
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = authService.getUserByEmail(userDetails.getUsername());
        List<ReviewResponse> reviews = reviewService.getReviewsByUserId(user.getId());
        return ResponseEntity.ok(ApiResponse.success(reviews));
    }
}
