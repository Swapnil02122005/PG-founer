package com.pgfinder.controller;

import com.pgfinder.dto.ApiResponse;
import com.pgfinder.model.Facility;
import com.pgfinder.repository.FacilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Facility Controller
 * 
 * Handles facility/amenity operations.
 * Base URL: /api/facilities
 */
@RestController
@RequestMapping("/api/facilities")
public class FacilityController {
    
    @Autowired
    private FacilityRepository facilityRepository;
    
    /**
     * Get all facilities
     * GET /api/facilities
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<Facility>>> getAllFacilities() {
        List<Facility> facilities = facilityRepository.findAll();
        return ResponseEntity.ok(ApiResponse.success(facilities));
    }
    
    /**
     * Get facility by ID
     * GET /api/facilities/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Facility>> getFacilityById(@PathVariable Long id) {
        return facilityRepository.findById(id)
                .map(facility -> ResponseEntity.ok(ApiResponse.success(facility)))
                .orElse(ResponseEntity.badRequest().body(ApiResponse.error("Facility not found")));
    }
}
