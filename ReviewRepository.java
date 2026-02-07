package com.pgfinder.repository;

import com.pgfinder.model.PgListing;
import com.pgfinder.model.Review;
import com.pgfinder.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Review Repository - Database operations for Review entity
 */
@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    
    // Find all reviews for a PG
    List<Review> findByPgListingIdAndIsApprovedTrueOrderByCreatedAtDesc(Long pgId);
    
    // Find all reviews by a user
    List<Review> findByUserId(Long userId);
    
    // Check if user has already reviewed a PG
    boolean existsByUserAndPgListing(User user, PgListing pgListing);
    
    // Find specific review by user and PG
    Optional<Review> findByUserIdAndPgListingId(Long userId, Long pgId);
    
    // Calculate average rating for a PG
    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.pgListing.id = :pgId AND r.isApproved = true")
    Double calculateAverageRating(@Param("pgId") Long pgId);
    
    // Count reviews for a PG
    long countByPgListingIdAndIsApprovedTrue(Long pgId);
    
    // Find reviews pending approval
    List<Review> findByIsApprovedFalse();
}
