package com.pgfinder.dto;

import com.pgfinder.model.User.UserRole;
import jakarta.validation.constraints.*;

/**
 * Authentication DTOs - Data Transfer Objects for authentication operations
 */
public class AuthDto {
    
    /**
     * Login Request DTO
     */
    public static class LoginRequest {
        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        private String email;
        
        @NotBlank(message = "Password is required")
        private String password;
        
        // Getters and Setters
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
    
    /**
     * Registration Request DTO
     */
    public static class RegisterRequest {
        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        private String email;
        
        @Pattern(regexp = "^[0-9]{10}$", message = "Mobile must be 10 digits")
        private String mobile;
        
        @NotBlank(message = "Password is required")
        @Size(min = 6, message = "Password must be at least 6 characters")
        private String password;
        
        @NotBlank(message = "Full name is required")
        private String fullName;
        
        @NotNull(message = "User role is required")
        private UserRole userRole;
        
        private String address;
        private String city;
        
        // Getters and Setters
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getMobile() { return mobile; }
        public void setMobile(String mobile) { this.mobile = mobile; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getFullName() { return fullName; }
        public void setFullName(String fullName) { this.fullName = fullName; }
        public UserRole getUserRole() { return userRole; }
        public void setUserRole(UserRole userRole) { this.userRole = userRole; }
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
    }
    
    /**
     * Authentication Response DTO (returned after successful login)
     */
    public static class AuthResponse {
        private String token;
        private String tokenType = "Bearer";
        private Long userId;
        private String email;
        private String fullName;
        private UserRole userRole;
        
        public AuthResponse(String token, Long userId, String email, String fullName, UserRole userRole) {
            this.token = token;
            this.userId = userId;
            this.email = email;
            this.fullName = fullName;
            this.userRole = userRole;
        }
        
        // Getters
        public String getToken() { return token; }
        public String getTokenType() { return tokenType; }
        public Long getUserId() { return userId; }
        public String getEmail() { return email; }
        public String getFullName() { return fullName; }
        public UserRole getUserRole() { return userRole; }
    }
    
    /**
     * User Profile DTO
     */
    public static class UserProfile {
        private Long id;
        private String email;
        private String mobile;
        private String fullName;
        private UserRole userRole;
        private String profileImage;
        private String address;
        private String city;
        private Boolean isVerified;
        
        // Getters and Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getMobile() { return mobile; }
        public void setMobile(String mobile) { this.mobile = mobile; }
        public String getFullName() { return fullName; }
        public void setFullName(String fullName) { this.fullName = fullName; }
        public UserRole getUserRole() { return userRole; }
        public void setUserRole(UserRole userRole) { this.userRole = userRole; }
        public String getProfileImage() { return profileImage; }
        public void setProfileImage(String profileImage) { this.profileImage = profileImage; }
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public Boolean getIsVerified() { return isVerified; }
        public void setIsVerified(Boolean isVerified) { this.isVerified = isVerified; }
    }
}
