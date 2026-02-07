package com.pgfinder.service;

import com.pgfinder.dto.PgListingDto.*;
import com.pgfinder.model.*;
import com.pgfinder.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * PG Listing Service
 * 
 * Handles all business logic for PG listings including CRUD and search.
 */
@Service
public class PgListingService {
    
    @Autowired
    private PgListingRepository pgListingRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private FacilityRepository facilityRepository;
    
    @Autowired
    private PgImageRepository pgImageRepository;
    
    /**
     * Create a new PG listing
     */
    @Transactional
    public PgResponse createPgListing(CreatePgRequest request, Long ownerId) {
        // Find owner
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
        
        // Create PG listing
        PgListing pg = new PgListing();
        pg.setOwner(owner);
        pg.setPgName(request.getPgName());
        pg.setDescription(request.getDescription());
        pg.setAddress(request.getAddress());
        pg.setCity(request.getCity());
        pg.setArea(request.getArea());
        pg.setState(request.getState());
        pg.setPincode(request.getPincode());
        pg.setLatitude(request.getLatitude());
        pg.setLongitude(request.getLongitude());
        pg.setTotalRooms(request.getTotalRooms() != null ? request.getTotalRooms() : 0);
        pg.setAvailableRooms(request.getAvailableRooms() != null ? request.getAvailableRooms() : 0);
        pg.setPricePerMonth(request.getPricePerMonth());
        pg.setSecurityDeposit(request.getSecurityDeposit());
        pg.setFoodIncluded(request.getFoodIncluded());
        pg.setFoodPricePerMonth(request.getFoodPricePerMonth());
        pg.setPgType(request.getPgType());
        pg.setRoomType(request.getRoomType() != null ? request.getRoomType() : PgListing.RoomType.SINGLE);
        pg.setIsApproved(false); // Requires admin approval
        pg.setIsActive(true);
        
        // Set facilities if provided
        if (request.getFacilityIds() != null && !request.getFacilityIds().isEmpty()) {
            Set<Facility> facilities = new HashSet<>(facilityRepository.findAllById(request.getFacilityIds()));
            pg.setFacilities(facilities);
        }
        
        // Save PG listing
        PgListing savedPg = pgListingRepository.save(pg);
        
        return convertToResponse(savedPg);
    }
    
    /**
     * Update an existing PG listing
     */
    @Transactional
    public PgResponse updatePgListing(Long pgId, CreatePgRequest request, Long ownerId) {
        PgListing pg = pgListingRepository.findById(pgId)
                .orElseThrow(() -> new RuntimeException("PG listing not found"));
        
        // Verify ownership
        if (!pg.getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("You don't have permission to update this listing");
        }
        
        // Update fields
        pg.setPgName(request.getPgName());
        pg.setDescription(request.getDescription());
        pg.setAddress(request.getAddress());
        pg.setCity(request.getCity());
        pg.setArea(request.getArea());
        pg.setState(request.getState());
        pg.setPincode(request.getPincode());
        pg.setLatitude(request.getLatitude());
        pg.setLongitude(request.getLongitude());
        pg.setTotalRooms(request.getTotalRooms());
        pg.setAvailableRooms(request.getAvailableRooms());
        pg.setPricePerMonth(request.getPricePerMonth());
        pg.setSecurityDeposit(request.getSecurityDeposit());
        pg.setFoodIncluded(request.getFoodIncluded());
        pg.setFoodPricePerMonth(request.getFoodPricePerMonth());
        pg.setPgType(request.getPgType());
        pg.setRoomType(request.getRoomType());
        
        // Update facilities
        if (request.getFacilityIds() != null) {
            Set<Facility> facilities = new HashSet<>(facilityRepository.findAllById(request.getFacilityIds()));
            pg.setFacilities(facilities);
        }
        
        PgListing updatedPg = pgListingRepository.save(pg);
        return convertToResponse(updatedPg);
    }
    
    /**
     * Delete a PG listing
     */
    @Transactional
    public void deletePgListing(Long pgId, Long ownerId) {
        PgListing pg = pgListingRepository.findById(pgId)
                .orElseThrow(() -> new RuntimeException("PG listing not found"));
        
        // Verify ownership
        if (!pg.getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("You don't have permission to delete this listing");
        }
        
        pgListingRepository.delete(pg);
    }
    
    /**
     * Get PG listing by ID
     */
    public PgResponse getPgById(Long pgId) {
        PgListing pg = pgListingRepository.findById(pgId)
                .orElseThrow(() -> new RuntimeException("PG listing not found"));
        return convertToResponse(pg);
    }
    
    /**
     * Get all approved and active PG listings
     */
    public List<PgResponse> getAllApprovedPgListings() {
        return pgListingRepository.findByIsApprovedTrueAndIsActiveTrue()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Get PG listings by owner
     */
    public List<PgResponse> getPgListingsByOwner(Long ownerId) {
        return pgListingRepository.findByOwnerId(ownerId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Search PG listings with filters
     */
    public Page<PgResponse> searchPgListings(SearchFilter filter) {
        // Create pageable with sorting
        Sort sort = filter.getSortDirection().equalsIgnoreCase("asc") 
                ? Sort.by(filter.getSortBy()).ascending()
                : Sort.by(filter.getSortBy()).descending();
        
        Pageable pageable = PageRequest.of(filter.getPage(), filter.getSize(), sort);
        
        // Search with filters
        Page<PgListing> pgListings = pgListingRepository.searchPgListings(
                filter.getCity(),
                filter.getArea(),
                filter.getMinPrice(),
                filter.getMaxPrice(),
                filter.getPgType(),
                filter.getFoodIncluded(),
                pageable
        );
        
        return pgListings.map(this::convertToResponse);
    }
    
    /**
     * Search by keyword
     */
    public List<PgResponse> searchByKeyword(String keyword) {
        return pgListingRepository.searchByKeyword(keyword)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Get top rated PGs
     */
    public List<PgResponse> getTopRatedPgListings(int limit) {
        return pgListingRepository.findByIsApprovedTrueAndIsActiveTrueOrderByAverageRatingDesc()
                .stream()
                .limit(limit)
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Get recently added PGs
     */
    public List<PgResponse> getRecentPgListings(int limit) {
        return pgListingRepository.findByIsApprovedTrueAndIsActiveTrueOrderByCreatedAtDesc()
                .stream()
                .limit(limit)
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Approve PG listing (Admin only)
     */
    @Transactional
    public PgResponse approvePgListing(Long pgId) {
        PgListing pg = pgListingRepository.findById(pgId)
                .orElseThrow(() -> new RuntimeException("PG listing not found"));
        pg.setIsApproved(true);
        return convertToResponse(pgListingRepository.save(pg));
    }
    
    /**
     * Get pending approval listings (Admin only)
     */
    public List<PgResponse> getPendingApprovalListings() {
        return pgListingRepository.findByIsApprovedFalseAndIsActiveTrue()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Convert entity to response DTO
     */
    private PgResponse convertToResponse(PgListing pg) {
        PgResponse response = new PgResponse();
        response.setId(pg.getId());
        response.setPgName(pg.getPgName());
        response.setDescription(pg.getDescription());
        response.setAddress(pg.getAddress());
        response.setCity(pg.getCity());
        response.setArea(pg.getArea());
        response.setState(pg.getState());
        response.setPincode(pg.getPincode());
        response.setLatitude(pg.getLatitude());
        response.setLongitude(pg.getLongitude());
        response.setTotalRooms(pg.getTotalRooms());
        response.setAvailableRooms(pg.getAvailableRooms());
        response.setPricePerMonth(pg.getPricePerMonth());
        response.setSecurityDeposit(pg.getSecurityDeposit());
        response.setFoodIncluded(pg.getFoodIncluded());
        response.setFoodPricePerMonth(pg.getFoodPricePerMonth());
        response.setPgType(pg.getPgType());
        response.setRoomType(pg.getRoomType());
        response.setAverageRating(pg.getAverageRating());
        response.setTotalReviews(pg.getTotalReviews());
        response.setIsApproved(pg.getIsApproved());
        
        // Set facilities
        if (pg.getFacilities() != null) {
            response.setFacilities(pg.getFacilities().stream()
                    .map(f -> new PgResponse.FacilityDto(f.getId(), f.getName(), f.getIcon()))
                    .collect(Collectors.toList()));
        }
        
        // Set images
        List<PgImage> images = pgImageRepository.findByPgListingId(pg.getId());
        if (images != null && !images.isEmpty()) {
            response.setImageUrls(images.stream()
                    .map(PgImage::getImageUrl)
                    .collect(Collectors.toList()));
            
            // Set primary image
            images.stream()
                    .filter(PgImage::getIsPrimary)
                    .findFirst()
                    .ifPresent(img -> response.setPrimaryImageUrl(img.getImageUrl()));
        }
        
        // Set owner info
        User owner = pg.getOwner();
        response.setOwner(new PgResponse.OwnerInfo(
                owner.getId(),
                owner.getFullName(),
                owner.getMobile(),
                owner.getEmail()
        ));
        
        return response;
    }
}
