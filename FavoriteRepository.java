package com.pgfinder.repository;

import com.pgfinder.model.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Favorite Repository - Database operations for Favorite entity
 */
@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    
    // Find all favorites for a user
    List<Favorite> findByUserId(Long userId);
    
    // Find specific favorite
    Optional<Favorite> findByUserIdAndPgListingId(Long userId, Long pgId);
    
    // Check if PG is favorited by user
    boolean existsByUserIdAndPgListingId(Long userId, Long pgId);
    
    // Delete favorite
    void deleteByUserIdAndPgListingId(Long userId, Long pgId);
    
    // Count favorites for a PG
    long countByPgListingId(Long pgId);
}
