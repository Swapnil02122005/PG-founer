package com.pgfinder.repository;

import com.pgfinder.model.PgListing;
import com.pgfinder.model.PgListing.PgType;
import com.pgfinder.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * PG Listing Repository - Database operations for PgListing entity
 * 
 * Includes custom queries for search and filter functionality.
 */
@Repository
public interface PgListingRepository extends JpaRepository<PgListing, Long> {
    
    // Find all approved and active listings
    List<PgListing> findByIsApprovedTrueAndIsActiveTrue();
    
    // Find PGs by owner
    List<PgListing> findByOwner(User owner);
    
    // Find PGs by owner ID
    List<PgListing> findByOwnerId(Long ownerId);
    
    // Find by city (case-insensitive)
    List<PgListing> findByCityIgnoreCaseAndIsApprovedTrueAndIsActiveTrue(String city);
    
    // Find by area (case-insensitive)
    List<PgListing> findByAreaIgnoreCaseAndIsApprovedTrueAndIsActiveTrue(String area);
    
    // Find by PG type
    List<PgListing> findByPgTypeAndIsApprovedTrueAndIsActiveTrue(PgType pgType);
    
    // Find by price range
    List<PgListing> findByPricePerMonthBetweenAndIsApprovedTrueAndIsActiveTrue(
            BigDecimal minPrice, BigDecimal maxPrice);
    
    // Find PGs with food included
    List<PgListing> findByFoodIncludedTrueAndIsApprovedTrueAndIsActiveTrue();
    
    // Complex search query with multiple filters
    @Query("SELECT p FROM PgListing p WHERE " +
           "p.isApproved = true AND p.isActive = true " +
           "AND (:city IS NULL OR LOWER(p.city) LIKE LOWER(CONCAT('%', :city, '%'))) " +
           "AND (:area IS NULL OR LOWER(p.area) LIKE LOWER(CONCAT('%', :area, '%'))) " +
           "AND (:minPrice IS NULL OR p.pricePerMonth >= :minPrice) " +
           "AND (:maxPrice IS NULL OR p.pricePerMonth <= :maxPrice) " +
           "AND (:pgType IS NULL OR p.pgType = :pgType) " +
           "AND (:foodIncluded IS NULL OR p.foodIncluded = :foodIncluded)")
    Page<PgListing> searchPgListings(
            @Param("city") String city,
            @Param("area") String area,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("pgType") PgType pgType,
            @Param("foodIncluded") Boolean foodIncluded,
            Pageable pageable);
    
    // Search by keyword (name, city, or area)
    @Query("SELECT p FROM PgListing p WHERE " +
           "p.isApproved = true AND p.isActive = true " +
           "AND (LOWER(p.pgName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(p.city) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(p.area) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<PgListing> searchByKeyword(@Param("keyword") String keyword);
    
    // Find top rated PGs
    List<PgListing> findByIsApprovedTrueAndIsActiveTrueOrderByAverageRatingDesc();
    
    // Find recently added PGs
    List<PgListing> findByIsApprovedTrueAndIsActiveTrueOrderByCreatedAtDesc();
    
    // Count PGs by city
    long countByCityIgnoreCase(String city);
    
    // Find pending approval PGs (for admin)
    List<PgListing> findByIsApprovedFalseAndIsActiveTrue();
}
