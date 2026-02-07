package com.pgfinder.dto;

import com.pgfinder.model.PgListing.PgType;
import com.pgfinder.model.PgListing.RoomType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

/**
 * PG Listing DTOs - Data Transfer Objects for PG operations
 */
public class PgListingDto {
    
    /**
     * Create/Update PG Request DTO
     */
    public static class CreatePgRequest {
        @NotBlank(message = "PG name is required")
        private String pgName;
        
        private String description;
        
        @NotBlank(message = "Address is required")
        private String address;
        
        @NotBlank(message = "City is required")
        private String city;
        
        @NotBlank(message = "Area is required")
        private String area;
        
        @NotBlank(message = "State is required")
        private String state;
        
        private String pincode;
        private BigDecimal latitude;
        private BigDecimal longitude;
        
        @Min(value = 0, message = "Total rooms cannot be negative")
        private Integer totalRooms;
        
        @Min(value = 0, message = "Available rooms cannot be negative")
        private Integer availableRooms;
        
        @NotNull(message = "Price per month is required")
        @DecimalMin(value = "0.0", message = "Price must be positive")
        private BigDecimal pricePerMonth;
        
        private BigDecimal securityDeposit;
        private Boolean foodIncluded = false;
        private BigDecimal foodPricePerMonth;
        
        @NotNull(message = "PG type is required")
        private PgType pgType;
        
        private RoomType roomType;
        private Set<Long> facilityIds;
        
        // Getters and Setters
        public String getPgName() { return pgName; }
        public void setPgName(String pgName) { this.pgName = pgName; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public String getArea() { return area; }
        public void setArea(String area) { this.area = area; }
        public String getState() { return state; }
        public void setState(String state) { this.state = state; }
        public String getPincode() { return pincode; }
        public void setPincode(String pincode) { this.pincode = pincode; }
        public BigDecimal getLatitude() { return latitude; }
        public void setLatitude(BigDecimal latitude) { this.latitude = latitude; }
        public BigDecimal getLongitude() { return longitude; }
        public void setLongitude(BigDecimal longitude) { this.longitude = longitude; }
        public Integer getTotalRooms() { return totalRooms; }
        public void setTotalRooms(Integer totalRooms) { this.totalRooms = totalRooms; }
        public Integer getAvailableRooms() { return availableRooms; }
        public void setAvailableRooms(Integer availableRooms) { this.availableRooms = availableRooms; }
        public BigDecimal getPricePerMonth() { return pricePerMonth; }
        public void setPricePerMonth(BigDecimal pricePerMonth) { this.pricePerMonth = pricePerMonth; }
        public BigDecimal getSecurityDeposit() { return securityDeposit; }
        public void setSecurityDeposit(BigDecimal securityDeposit) { this.securityDeposit = securityDeposit; }
        public Boolean getFoodIncluded() { return foodIncluded; }
        public void setFoodIncluded(Boolean foodIncluded) { this.foodIncluded = foodIncluded; }
        public BigDecimal getFoodPricePerMonth() { return foodPricePerMonth; }
        public void setFoodPricePerMonth(BigDecimal foodPricePerMonth) { this.foodPricePerMonth = foodPricePerMonth; }
        public PgType getPgType() { return pgType; }
        public void setPgType(PgType pgType) { this.pgType = pgType; }
        public RoomType getRoomType() { return roomType; }
        public void setRoomType(RoomType roomType) { this.roomType = roomType; }
        public Set<Long> getFacilityIds() { return facilityIds; }
        public void setFacilityIds(Set<Long> facilityIds) { this.facilityIds = facilityIds; }
    }
    
    /**
     * PG Response DTO (for listing view)
     */
    public static class PgResponse {
        private Long id;
        private String pgName;
        private String description;
        private String address;
        private String city;
        private String area;
        private String state;
        private String pincode;
        private BigDecimal latitude;
        private BigDecimal longitude;
        private Integer totalRooms;
        private Integer availableRooms;
        private BigDecimal pricePerMonth;
        private BigDecimal securityDeposit;
        private Boolean foodIncluded;
        private BigDecimal foodPricePerMonth;
        private PgType pgType;
        private RoomType roomType;
        private BigDecimal averageRating;
        private Integer totalReviews;
        private Boolean isApproved;
        private List<FacilityDto> facilities;
        private List<String> imageUrls;
        private String primaryImageUrl;
        private OwnerInfo owner;
        
        // Nested classes
        public static class FacilityDto {
            private Long id;
            private String name;
            private String icon;
            
            public FacilityDto(Long id, String name, String icon) {
                this.id = id;
                this.name = name;
                this.icon = icon;
            }
            
            public Long getId() { return id; }
            public String getName() { return name; }
            public String getIcon() { return icon; }
        }
        
        public static class OwnerInfo {
            private Long id;
            private String fullName;
            private String mobile;
            private String email;
            
            public OwnerInfo(Long id, String fullName, String mobile, String email) {
                this.id = id;
                this.fullName = fullName;
                this.mobile = mobile;
                this.email = email;
            }
            
            public Long getId() { return id; }
            public String getFullName() { return fullName; }
            public String getMobile() { return mobile; }
            public String getEmail() { return email; }
        }
        
        // Getters and Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getPgName() { return pgName; }
        public void setPgName(String pgName) { this.pgName = pgName; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public String getArea() { return area; }
        public void setArea(String area) { this.area = area; }
        public String getState() { return state; }
        public void setState(String state) { this.state = state; }
        public String getPincode() { return pincode; }
        public void setPincode(String pincode) { this.pincode = pincode; }
        public BigDecimal getLatitude() { return latitude; }
        public void setLatitude(BigDecimal latitude) { this.latitude = latitude; }
        public BigDecimal getLongitude() { return longitude; }
        public void setLongitude(BigDecimal longitude) { this.longitude = longitude; }
        public Integer getTotalRooms() { return totalRooms; }
        public void setTotalRooms(Integer totalRooms) { this.totalRooms = totalRooms; }
        public Integer getAvailableRooms() { return availableRooms; }
        public void setAvailableRooms(Integer availableRooms) { this.availableRooms = availableRooms; }
        public BigDecimal getPricePerMonth() { return pricePerMonth; }
        public void setPricePerMonth(BigDecimal pricePerMonth) { this.pricePerMonth = pricePerMonth; }
        public BigDecimal getSecurityDeposit() { return securityDeposit; }
        public void setSecurityDeposit(BigDecimal securityDeposit) { this.securityDeposit = securityDeposit; }
        public Boolean getFoodIncluded() { return foodIncluded; }
        public void setFoodIncluded(Boolean foodIncluded) { this.foodIncluded = foodIncluded; }
        public BigDecimal getFoodPricePerMonth() { return foodPricePerMonth; }
        public void setFoodPricePerMonth(BigDecimal foodPricePerMonth) { this.foodPricePerMonth = foodPricePerMonth; }
        public PgType getPgType() { return pgType; }
        public void setPgType(PgType pgType) { this.pgType = pgType; }
        public RoomType getRoomType() { return roomType; }
        public void setRoomType(RoomType roomType) { this.roomType = roomType; }
        public BigDecimal getAverageRating() { return averageRating; }
        public void setAverageRating(BigDecimal averageRating) { this.averageRating = averageRating; }
        public Integer getTotalReviews() { return totalReviews; }
        public void setTotalReviews(Integer totalReviews) { this.totalReviews = totalReviews; }
        public Boolean getIsApproved() { return isApproved; }
        public void setIsApproved(Boolean isApproved) { this.isApproved = isApproved; }
        public List<FacilityDto> getFacilities() { return facilities; }
        public void setFacilities(List<FacilityDto> facilities) { this.facilities = facilities; }
        public List<String> getImageUrls() { return imageUrls; }
        public void setImageUrls(List<String> imageUrls) { this.imageUrls = imageUrls; }
        public String getPrimaryImageUrl() { return primaryImageUrl; }
        public void setPrimaryImageUrl(String primaryImageUrl) { this.primaryImageUrl = primaryImageUrl; }
        public OwnerInfo getOwner() { return owner; }
        public void setOwner(OwnerInfo owner) { this.owner = owner; }
    }
    
    /**
     * Search Filter DTO
     */
    public static class SearchFilter {
        private String keyword;
        private String city;
        private String area;
        private BigDecimal minPrice;
        private BigDecimal maxPrice;
        private PgType pgType;
        private Boolean foodIncluded;
        private Set<Long> facilityIds;
        private Integer page = 0;
        private Integer size = 10;
        private String sortBy = "createdAt";
        private String sortDirection = "desc";
        
        // Getters and Setters
        public String getKeyword() { return keyword; }
        public void setKeyword(String keyword) { this.keyword = keyword; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public String getArea() { return area; }
        public void setArea(String area) { this.area = area; }
        public BigDecimal getMinPrice() { return minPrice; }
        public void setMinPrice(BigDecimal minPrice) { this.minPrice = minPrice; }
        public BigDecimal getMaxPrice() { return maxPrice; }
        public void setMaxPrice(BigDecimal maxPrice) { this.maxPrice = maxPrice; }
        public PgType getPgType() { return pgType; }
        public void setPgType(PgType pgType) { this.pgType = pgType; }
        public Boolean getFoodIncluded() { return foodIncluded; }
        public void setFoodIncluded(Boolean foodIncluded) { this.foodIncluded = foodIncluded; }
        public Set<Long> getFacilityIds() { return facilityIds; }
        public void setFacilityIds(Set<Long> facilityIds) { this.facilityIds = facilityIds; }
        public Integer getPage() { return page; }
        public void setPage(Integer page) { this.page = page; }
        public Integer getSize() { return size; }
        public void setSize(Integer size) { this.size = size; }
        public String getSortBy() { return sortBy; }
        public void setSortBy(String sortBy) { this.sortBy = sortBy; }
        public String getSortDirection() { return sortDirection; }
        public void setSortDirection(String sortDirection) { this.sortDirection = sortDirection; }
    }
}
