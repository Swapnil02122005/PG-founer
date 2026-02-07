package com.pgfinder.repository;

import com.pgfinder.model.PgImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * PgImage Repository - Database operations for PgImage entity
 */
@Repository
public interface PgImageRepository extends JpaRepository<PgImage, Long> {
    
    // Find all images for a PG
    List<PgImage> findByPgListingId(Long pgId);
    
    // Find primary image for a PG
    Optional<PgImage> findByPgListingIdAndIsPrimaryTrue(Long pgId);
    
    // Delete all images for a PG
    void deleteByPgListingId(Long pgId);
}
