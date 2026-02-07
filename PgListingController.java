package com.pgfinder.controller;

import com.pgfinder.dto.ApiResponse;
import com.pgfinder.dto.PgListingDto.*;
import com.pgfinder.model.User;
import com.pgfinder.service.AuthService;
import com.pgfinder.service.PgListingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * PG Listing Controller
 * 
 * Handles all PG listing operations including CRUD and search.
 * Base URL: /api/pg
 */
@RestController
@RequestMapping("/api/pg")
public class PgListingController {
    
    @Autowired
    private PgListingService pgListingService;
    
    @Autowired
    private AuthService authService;
    
    /**
     * Get all approved PG listings
     * GET /api/pg
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<PgResponse>>> getAllPgListings() {
        List<PgResponse> listings = pgListingService.getAllApprovedPgListings();
        return ResponseEntity.ok(ApiResponse.success(listings));
    }
    
    /**
     * Get PG listing by ID
     * GET /api/pg/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PgResponse>> getPgById(@PathVariable Long id) {
        try {
            PgResponse pg = pgListingService.getPgById(id);
            return ResponseEntity.ok(ApiResponse.success(pg));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Create new PG listing (Owner only)
     * POST /api/pg
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<PgResponse>> createPgListing(
            @Valid @RequestBody CreatePgRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            User user = authService.getUserByEmail(userDetails.getUsername());
            PgResponse pg = pgListingService.createPgListing(request, user.getId());
            return ResponseEntity.ok(ApiResponse.success("PG listing created successfully", pg));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Update PG listing (Owner only)
     * PUT /api/pg/{id}
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<PgResponse>> updatePgListing(
            @PathVariable Long id,
            @Valid @RequestBody CreatePgRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            User user = authService.getUserByEmail(userDetails.getUsername());
            PgResponse pg = pgListingService.updatePgListing(id, request, user.getId());
            return ResponseEntity.ok(ApiResponse.success("PG listing updated successfully", pg));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Delete PG listing (Owner only)
     * DELETE /api/pg/{id}
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deletePgListing(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            User user = authService.getUserByEmail(userDetails.getUsername());
            pgListingService.deletePgListing(id, user.getId());
            return ResponseEntity.ok(ApiResponse.success("PG listing deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Search PG listings with filters
     * POST /api/pg/search
     */
    @PostMapping("/search")
    public ResponseEntity<ApiResponse<Page<PgResponse>>> searchPgListings(@RequestBody SearchFilter filter) {
        Page<PgResponse> results = pgListingService.searchPgListings(filter);
        return ResponseEntity.ok(ApiResponse.success(results));
    }
    
    /**
     * Quick search by keyword
     * GET /api/pg/search?keyword=xxx
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<PgResponse>>> searchByKeyword(@RequestParam String keyword) {
        List<PgResponse> results = pgListingService.searchByKeyword(keyword);
        return ResponseEntity.ok(ApiResponse.success(results));
    }
    
    /**
     * Get top rated PG listings
     * GET /api/pg/top-rated
     */
    @GetMapping("/top-rated")
    public ResponseEntity<ApiResponse<List<PgResponse>>> getTopRatedPgListings(
            @RequestParam(defaultValue = "10") int limit) {
        List<PgResponse> listings = pgListingService.getTopRatedPgListings(limit);
        return ResponseEntity.ok(ApiResponse.success(listings));
    }
    
    /**
     * Get recently added PG listings
     * GET /api/pg/recent
     */
    @GetMapping("/recent")
    public ResponseEntity<ApiResponse<List<PgResponse>>> getRecentPgListings(
            @RequestParam(defaultValue = "10") int limit) {
        List<PgResponse> listings = pgListingService.getRecentPgListings(limit);
        return ResponseEntity.ok(ApiResponse.success(listings));
    }
    
    /**
     * Get PG listings by owner (Owner dashboard)
     * GET /api/pg/my-listings
     */
    @GetMapping("/my-listings")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<PgResponse>>> getMyListings(
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = authService.getUserByEmail(userDetails.getUsername());
        List<PgResponse> listings = pgListingService.getPgListingsByOwner(user.getId());
        return ResponseEntity.ok(ApiResponse.success(listings));
    }
}
