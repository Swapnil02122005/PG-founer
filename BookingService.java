package com.pgfinder.service;

import com.pgfinder.dto.ReviewBookingDto.*;
import com.pgfinder.model.Booking;
import com.pgfinder.model.Booking.BookingStatus;
import com.pgfinder.model.PgListing;
import com.pgfinder.model.User;
import com.pgfinder.repository.BookingRepository;
import com.pgfinder.repository.PgListingRepository;
import com.pgfinder.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Booking Service
 * 
 * Handles all business logic for booking requests and inquiries.
 */
@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private PgListingRepository pgListingRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    /**
     * Create a new booking request
     */
    @Transactional
    public BookingResponse createBooking(CreateBookingRequest request, Long studentId) {
        // Find student
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        
        // Find PG listing
        PgListing pgListing = pgListingRepository.findById(request.getPgId())
                .orElseThrow(() -> new RuntimeException("PG listing not found"));
        
        // Check if student already has a pending booking for this PG
        if (bookingRepository.existsByStudentIdAndPgListingIdAndStatus(studentId, request.getPgId(), BookingStatus.PENDING)) {
            throw new RuntimeException("You already have a pending booking for this PG");
        }
        
        // Check if PG has available rooms
        if (pgListing.getAvailableRooms() <= 0) {
            throw new RuntimeException("No rooms available for this PG");
        }
        
        // Create booking
        Booking booking = new Booking();
        booking.setStudent(student);
        booking.setPgListing(pgListing);
        booking.setOwner(pgListing.getOwner());
        booking.setBookingDate(LocalDate.now());
        booking.setMoveInDate(request.getMoveInDate());
        booking.setMessage(request.getMessage());
        booking.setStatus(BookingStatus.PENDING);
        
        Booking savedBooking = bookingRepository.save(booking);
        return convertToResponse(savedBooking);
    }
    
    /**
     * Update booking status (Owner action)
     */
    @Transactional
    public BookingResponse updateBookingStatus(Long bookingId, UpdateBookingStatusRequest request, Long ownerId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        // Verify ownership
        if (!booking.getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("You don't have permission to update this booking");
        }
        
        booking.setStatus(request.getStatus());
        booking.setOwnerResponse(request.getOwnerResponse());
        
        // If approved, decrement available rooms
        if (request.getStatus() == BookingStatus.APPROVED) {
            PgListing pg = booking.getPgListing();
            if (pg.getAvailableRooms() > 0) {
                pg.setAvailableRooms(pg.getAvailableRooms() - 1);
                pgListingRepository.save(pg);
            }
        }
        
        Booking updatedBooking = bookingRepository.save(booking);
        return convertToResponse(updatedBooking);
    }
    
    /**
     * Cancel booking (Student action)
     */
    @Transactional
    public BookingResponse cancelBooking(Long bookingId, Long studentId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        // Verify ownership
        if (!booking.getStudent().getId().equals(studentId)) {
            throw new RuntimeException("You don't have permission to cancel this booking");
        }
        
        // Can only cancel pending bookings
        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Cannot cancel booking with status: " + booking.getStatus());
        }
        
        booking.setStatus(BookingStatus.CANCELLED);
        Booking cancelledBooking = bookingRepository.save(booking);
        return convertToResponse(cancelledBooking);
    }
    
    /**
     * Get booking by ID
     */
    public BookingResponse getBookingById(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        return convertToResponse(booking);
    }
    
    /**
     * Get bookings by student
     */
    public List<BookingResponse> getBookingsByStudent(Long studentId) {
        return bookingRepository.findByStudentIdOrderByCreatedAtDesc(studentId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Get bookings for a PG owner
     */
    public List<BookingResponse> getBookingsByOwner(Long ownerId) {
        return bookingRepository.findByOwnerIdOrderByCreatedAtDesc(ownerId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Get pending bookings for owner
     */
    public List<BookingResponse> getPendingBookingsForOwner(Long ownerId) {
        return bookingRepository.findByOwnerIdAndStatus(ownerId, BookingStatus.PENDING)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Convert entity to response DTO
     */
    private BookingResponse convertToResponse(Booking booking) {
        BookingResponse response = new BookingResponse();
        response.setId(booking.getId());
        response.setPgId(booking.getPgListing().getId());
        response.setPgName(booking.getPgListing().getPgName());
        response.setPgAddress(booking.getPgListing().getAddress());
        response.setStudentId(booking.getStudent().getId());
        response.setStudentName(booking.getStudent().getFullName());
        response.setStudentEmail(booking.getStudent().getEmail());
        response.setStudentMobile(booking.getStudent().getMobile());
        response.setOwnerId(booking.getOwner().getId());
        response.setOwnerName(booking.getOwner().getFullName());
        response.setBookingDate(booking.getBookingDate());
        response.setMoveInDate(booking.getMoveInDate());
        response.setStatus(booking.getStatus());
        response.setMessage(booking.getMessage());
        response.setOwnerResponse(booking.getOwnerResponse());
        response.setCreatedAt(booking.getCreatedAt());
        return response;
    }
}
