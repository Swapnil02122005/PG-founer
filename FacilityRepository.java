package com.pgfinder.repository;

import com.pgfinder.model.Facility;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Facility Repository - Database operations for Facility entity
 */
@Repository
public interface FacilityRepository extends JpaRepository<Facility, Long> {
    
    // Find facility by name
    Optional<Facility> findByName(String name);
    
    // Check if facility exists
    boolean existsByName(String name);
}
