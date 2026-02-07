package com.pgfinder.repository;

import com.pgfinder.model.User;
import com.pgfinder.model.User.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * User Repository - Database operations for User entity
 * 
 * Spring Data JPA automatically implements these methods.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Find user by email (for login)
    Optional<User> findByEmail(String email);
    
    // Find user by mobile number
    Optional<User> findByMobile(String mobile);
    
    // Check if email exists (for registration validation)
    boolean existsByEmail(String email);
    
    // Check if mobile exists
    boolean existsByMobile(String mobile);
    
    // Find all users by role
    List<User> findByUserRole(UserRole userRole);
    
    // Find active users by role
    List<User> findByUserRoleAndIsActiveTrue(UserRole userRole);
    
    // Find by email or mobile (for flexible login)
    Optional<User> findByEmailOrMobile(String email, String mobile);
}
