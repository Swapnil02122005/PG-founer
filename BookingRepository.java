package com.pgfinder.repository;

import com.pgfinder.model.Booking;
import com.pgfinder.model.Booking.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Booking Repository - Database operations for Booking entity
 */
@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    // Find bookings by student
    List<Booking> findByStudentIdOrderByCreatedAtDesc(Long studentId);
    
    // Find bookings for a PG owner
    List<Booking> findByOwnerIdOrderByCreatedAtDesc(Long ownerId);
    
    // Find bookings for a specific PG
    List<Booking> findByPgListingId(Long pgId);
    
    // Find bookings by status
    List<Booking> findByStatus(BookingStatus status);
    
    // Find bookings by student and status
    List<Booking> findByStudentIdAndStatus(Long studentId, BookingStatus status);
    
    // Find bookings by owner and status
    List<Booking> findByOwnerIdAndStatus(Long ownerId, BookingStatus status);
    
    // Check if student has pending booking for a PG
    boolean existsByStudentIdAndPgListingIdAndStatus(Long studentId, Long pgId, BookingStatus status);
}
