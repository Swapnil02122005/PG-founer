package com.pgfinder.controller;

import com.pgfinder.dto.ApiResponse;
import com.pgfinder.dto.ReviewBookingDto.*;
import com.pgfinder.model.User;
import com.pgfinder.service.AuthService;
import com.pgfinder.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Booking Controller
 * 
 * Handles booking/inquiry operations.
 * Base URL: /api/bookings
 */
@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    
    @Autowired
    private BookingService bookingService;
    
    @Autowired
    private AuthService authService;
    
    /**
     * Create a new booking request (Student)
     * POST /api/bookings
     */
    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ApiResponse<BookingResponse>> createBooking(
            @Valid @RequestBody CreateBookingRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            User user = authService.getUserByEmail(userDetails.getUsername());
            BookingResponse booking = bookingService.createBooking(request, user.getId());
            return ResponseEntity.ok(ApiResponse.success("Booking request sent successfully", booking));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Update booking status (Owner)
     * PUT /api/bookings/{id}/status
     */
    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<BookingResponse>> updateBookingStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateBookingStatusRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            User user = authService.getUserByEmail(userDetails.getUsername());
            BookingResponse booking = bookingService.updateBookingStatus(id, request, user.getId());
            return ResponseEntity.ok(ApiResponse.success("Booking status updated", booking));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Cancel booking (Student)
     * PUT /api/bookings/{id}/cancel
     */
    @PutMapping("/{id}/cancel")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ApiResponse<BookingResponse>> cancelBooking(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            User user = authService.getUserByEmail(userDetails.getUsername());
            BookingResponse booking = bookingService.cancelBooking(id, user.getId());
            return ResponseEntity.ok(ApiResponse.success("Booking cancelled", booking));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Get booking by ID
     * GET /api/bookings/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookingResponse>> getBookingById(@PathVariable Long id) {
        try {
            BookingResponse booking = bookingService.getBookingById(id);
            return ResponseEntity.ok(ApiResponse.success(booking));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Get student's bookings
     * GET /api/bookings/my-bookings
     */
    @GetMapping("/my-bookings")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ApiResponse<List<BookingResponse>>> getMyBookings(
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = authService.getUserByEmail(userDetails.getUsername());
        List<BookingResponse> bookings = bookingService.getBookingsByStudent(user.getId());
        return ResponseEntity.ok(ApiResponse.success(bookings));
    }
    
    /**
     * Get owner's received bookings
     * GET /api/bookings/received
     */
    @GetMapping("/received")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<BookingResponse>>> getReceivedBookings(
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = authService.getUserByEmail(userDetails.getUsername());
        List<BookingResponse> bookings = bookingService.getBookingsByOwner(user.getId());
        return ResponseEntity.ok(ApiResponse.success(bookings));
    }
    
    /**
     * Get pending bookings for owner
     * GET /api/bookings/pending
     */
    @GetMapping("/pending")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<BookingResponse>>> getPendingBookings(
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = authService.getUserByEmail(userDetails.getUsername());
        List<BookingResponse> bookings = bookingService.getPendingBookingsForOwner(user.getId());
        return ResponseEntity.ok(ApiResponse.success(bookings));
    }
}
