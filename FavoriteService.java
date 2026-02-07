package com.pgfinder.service;

import com.pgfinder.dto.PgListingDto.PgResponse;
import com.pgfinder.model.Favorite;
import com.pgfinder.model.PgListing;
import com.pgfinder.model.User;
import com.pgfinder.repository.FavoriteRepository;
import com.pgfinder.repository.PgListingRepository;
import com.pgfinder.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Favorite Service
 * 
 * Handles save/unsave PG listings for students.
 */
@Service
public class FavoriteService {
    
    @Autowired
    private FavoriteRepository favoriteRepository;
    
    @Autowired
    private PgListingRepository pgListingRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PgListingService pgListingService;
    
    /**
     * Add PG to favorites
     */
    @Transactional
    public void addToFavorites(Long pgId, Long userId) {
        // Check if already favorited
        if (favoriteRepository.existsByUserIdAndPgListingId(userId, pgId)) {
            throw new RuntimeException("PG is already in your favorites");
        }
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        PgListing pgListing = pgListingRepository.findById(pgId)
                .orElseThrow(() -> new RuntimeException("PG listing not found"));
        
        Favorite favorite = new Favorite(user, pgListing);
        favoriteRepository.save(favorite);
    }
    
    /**
     * Remove PG from favorites
     */
    @Transactional
    public void removeFromFavorites(Long pgId, Long userId) {
        if (!favoriteRepository.existsByUserIdAndPgListingId(userId, pgId)) {
            throw new RuntimeException("PG is not in your favorites");
        }
        
        favoriteRepository.deleteByUserIdAndPgListingId(userId, pgId);
    }
    
    /**
     * Get all favorites for a user
     */
    public List<PgResponse> getFavoritesByUser(Long userId) {
        return favoriteRepository.findByUserId(userId)
                .stream()
                .map(fav -> pgListingService.getPgById(fav.getPgListing().getId()))
                .collect(Collectors.toList());
    }
    
    /**
     * Check if PG is favorited by user
     */
    public boolean isFavorited(Long pgId, Long userId) {
        return favoriteRepository.existsByUserIdAndPgListingId(userId, pgId);
    }
}
