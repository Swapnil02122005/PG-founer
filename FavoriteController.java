package com.pgfinder.controller;

import com.pgfinder.dto.ApiResponse;
import com.pgfinder.dto.PgListingDto.PgResponse;
import com.pgfinder.model.User;
import com.pgfinder.service.AuthService;
import com.pgfinder.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Favorite Controller
 * 
 * Handles save/favorite PG operations.
 * Base URL: /api/favorites
 */
@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {
    
    @Autowired
    private FavoriteService favoriteService;
    
    @Autowired
    private AuthService authService;
    
    /**
     * Get user's favorite PG listings
     * GET /api/favorites
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<PgResponse>>> getFavorites(
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = authService.getUserByEmail(userDetails.getUsername());
        List<PgResponse> favorites = favoriteService.getFavoritesByUser(user.getId());
        return ResponseEntity.ok(ApiResponse.success(favorites));
    }
    
    /**
     * Add PG to favorites
     * POST /api/favorites/{pgId}
     */
    @PostMapping("/{pgId}")
    public ResponseEntity<ApiResponse<Void>> addToFavorites(
            @PathVariable Long pgId,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            User user = authService.getUserByEmail(userDetails.getUsername());
            favoriteService.addToFavorites(pgId, user.getId());
            return ResponseEntity.ok(ApiResponse.success("Added to favorites"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Remove PG from favorites
     * DELETE /api/favorites/{pgId}
     */
    @DeleteMapping("/{pgId}")
    public ResponseEntity<ApiResponse<Void>> removeFromFavorites(
            @PathVariable Long pgId,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            User user = authService.getUserByEmail(userDetails.getUsername());
            favoriteService.removeFromFavorites(pgId, user.getId());
            return ResponseEntity.ok(ApiResponse.success("Removed from favorites"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Check if PG is favorited
     * GET /api/favorites/check/{pgId}
     */
    @GetMapping("/check/{pgId}")
    public ResponseEntity<ApiResponse<Boolean>> isFavorited(
            @PathVariable Long pgId,
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = authService.getUserByEmail(userDetails.getUsername());
        boolean isFavorited = favoriteService.isFavorited(pgId, user.getId());
        return ResponseEntity.ok(ApiResponse.success(isFavorited));
    }
}
