-- =====================================================
-- PG Finder Database Schema
-- Database: MySQL
-- Description: Complete database schema for PG Finder application
-- =====================================================

-- Create Database
CREATE DATABASE IF NOT EXISTS pg_finder;
USE pg_finder;

-- =====================================================
-- Table: users
-- Description: Stores all user information (Students & PG Owners)
-- =====================================================
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(100) NOT NULL UNIQUE,
    mobile VARCHAR(15) UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    user_role ENUM('STUDENT', 'OWNER', 'ADMIN') NOT NULL DEFAULT 'STUDENT',
    profile_image VARCHAR(255),
    address TEXT,
    city VARCHAR(50),
    is_verified BOOLEAN DEFAULT FALSE,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    INDEX idx_email (email),
    INDEX idx_mobile (mobile),
    INDEX idx_user_role (user_role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Table: pg_listings
-- Description: Stores all PG accommodation listings
-- =====================================================
CREATE TABLE pg_listings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    owner_id BIGINT NOT NULL,
    pg_name VARCHAR(150) NOT NULL,
    description TEXT,
    address TEXT NOT NULL,
    city VARCHAR(50) NOT NULL,
    area VARCHAR(100) NOT NULL,
    state VARCHAR(50) NOT NULL,
    pincode VARCHAR(10),
    latitude DECIMAL(10, 8),
    longitude DECIMAL(11, 8),
    total_rooms INT NOT NULL DEFAULT 0,
    available_rooms INT NOT NULL DEFAULT 0,
    price_per_month DECIMAL(10, 2) NOT NULL,
    security_deposit DECIMAL(10, 2),
    food_included BOOLEAN DEFAULT FALSE,
    food_price_per_month DECIMAL(10, 2),
    pg_type ENUM('MALE', 'FEMALE', 'COED') NOT NULL DEFAULT 'COED',
    room_type ENUM('SINGLE', 'DOUBLE', 'TRIPLE', 'DORMITORY') DEFAULT 'SINGLE',
    is_approved BOOLEAN DEFAULT FALSE,
    is_active BOOLEAN DEFAULT TRUE,
    average_rating DECIMAL(2, 1) DEFAULT 0.0,
    total_reviews INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (owner_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_city (city),
    INDEX idx_area (area),
    INDEX idx_price (price_per_month),
    INDEX idx_pg_type (pg_type),
    INDEX idx_is_approved (is_approved),
    INDEX idx_owner (owner_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Table: facilities
-- Description: Master table for all available facilities
-- =====================================================
CREATE TABLE facilities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    icon VARCHAR(50),
    description VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insert default facilities
INSERT INTO facilities (name, icon, description) VALUES
('WiFi', 'wifi', 'High-speed internet connection'),
('AC', 'ac_unit', 'Air conditioning in rooms'),
('Parking', 'local_parking', 'Vehicle parking space'),
('Laundry', 'local_laundry_service', 'Laundry service available'),
('TV', 'tv', 'Television in common area'),
('Refrigerator', 'kitchen', 'Refrigerator access'),
('Gym', 'fitness_center', 'Gym/Fitness center'),
('Power Backup', 'battery_charging_full', '24/7 power backup'),
('Security', 'security', 'Security guard'),
('CCTV', 'videocam', 'CCTV surveillance'),
('Cleaning', 'cleaning_services', 'Room cleaning service'),
('Geyser', 'hot_tub', 'Hot water geyser'),
('Attached Bathroom', 'bathroom', 'Private attached bathroom'),
('Wardrobe', 'checkroom', 'Wardrobe/Cupboard'),
('Study Table', 'desk', 'Study table and chair');

-- =====================================================
-- Table: pg_facilities
-- Description: Junction table for PG listings and facilities (Many-to-Many)
-- =====================================================
CREATE TABLE pg_facilities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pg_id BIGINT NOT NULL,
    facility_id BIGINT NOT NULL,
    
    FOREIGN KEY (pg_id) REFERENCES pg_listings(id) ON DELETE CASCADE,
    FOREIGN KEY (facility_id) REFERENCES facilities(id) ON DELETE CASCADE,
    UNIQUE KEY unique_pg_facility (pg_id, facility_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Table: pg_images
-- Description: Stores images for PG listings
-- =====================================================
CREATE TABLE pg_images (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pg_id BIGINT NOT NULL,
    image_url VARCHAR(255) NOT NULL,
    is_primary BOOLEAN DEFAULT FALSE,
    caption VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (pg_id) REFERENCES pg_listings(id) ON DELETE CASCADE,
    INDEX idx_pg_id (pg_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Table: reviews
-- Description: Stores ratings and reviews for PG listings
-- =====================================================
CREATE TABLE reviews (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pg_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    rating INT NOT NULL CHECK (rating >= 1 AND rating <= 5),
    review_text TEXT,
    is_approved BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (pg_id) REFERENCES pg_listings(id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY unique_user_pg_review (user_id, pg_id),
    INDEX idx_pg_id (pg_id),
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Table: favorites
-- Description: Stores saved/favorite PGs for students
-- =====================================================
CREATE TABLE favorites (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    pg_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (pg_id) REFERENCES pg_listings(id) ON DELETE CASCADE,
    UNIQUE KEY unique_user_pg_favorite (user_id, pg_id),
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Table: bookings
-- Description: Stores booking requests/inquiries from students
-- =====================================================
CREATE TABLE bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pg_id BIGINT NOT NULL,
    student_id BIGINT NOT NULL,
    owner_id BIGINT NOT NULL,
    booking_date DATE NOT NULL,
    move_in_date DATE,
    status ENUM('PENDING', 'APPROVED', 'REJECTED', 'CANCELLED', 'COMPLETED') DEFAULT 'PENDING',
    message TEXT,
    owner_response TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (pg_id) REFERENCES pg_listings(id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (owner_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_pg_id (pg_id),
    INDEX idx_student_id (student_id),
    INDEX idx_owner_id (owner_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Table: chat_messages
-- Description: Stores chat messages between students and owners
-- =====================================================
CREATE TABLE chat_messages (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    sender_id BIGINT NOT NULL,
    receiver_id BIGINT NOT NULL,
    pg_id BIGINT,
    message TEXT NOT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (sender_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (receiver_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (pg_id) REFERENCES pg_listings(id) ON DELETE SET NULL,
    INDEX idx_sender (sender_id),
    INDEX idx_receiver (receiver_id),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Table: notifications
-- Description: Stores notifications for users
-- =====================================================
CREATE TABLE notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    message TEXT NOT NULL,
    notification_type ENUM('BOOKING', 'REVIEW', 'SYSTEM', 'CHAT') DEFAULT 'SYSTEM',
    is_read BOOLEAN DEFAULT FALSE,
    link VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_is_read (is_read)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Trigger: Update average rating when review is added
-- =====================================================
DELIMITER //
CREATE TRIGGER after_review_insert
AFTER INSERT ON reviews
FOR EACH ROW
BEGIN
    UPDATE pg_listings 
    SET average_rating = (SELECT AVG(rating) FROM reviews WHERE pg_id = NEW.pg_id),
        total_reviews = (SELECT COUNT(*) FROM reviews WHERE pg_id = NEW.pg_id)
    WHERE id = NEW.pg_id;
END//
DELIMITER ;

DELIMITER //
CREATE TRIGGER after_review_update
AFTER UPDATE ON reviews
FOR EACH ROW
BEGIN
    UPDATE pg_listings 
    SET average_rating = (SELECT AVG(rating) FROM reviews WHERE pg_id = NEW.pg_id),
        total_reviews = (SELECT COUNT(*) FROM reviews WHERE pg_id = NEW.pg_id)
    WHERE id = NEW.pg_id;
END//
DELIMITER ;

DELIMITER //
CREATE TRIGGER after_review_delete
AFTER DELETE ON reviews
FOR EACH ROW
BEGIN
    UPDATE pg_listings 
    SET average_rating = COALESCE((SELECT AVG(rating) FROM reviews WHERE pg_id = OLD.pg_id), 0),
        total_reviews = (SELECT COUNT(*) FROM reviews WHERE pg_id = OLD.pg_id)
    WHERE id = OLD.pg_id;
END//
DELIMITER ;

-- =====================================================
-- Sample Admin User (Password: admin123 - hashed with BCrypt)
-- =====================================================
INSERT INTO users (email, mobile, password, full_name, user_role, is_verified, is_active)
VALUES ('admin@pgfinder.com', '9999999999', '$2a$10$N9qo8uLOickgx2ZMRZoMy.MqnDLqQbJjKcpR6vvKwLfTh6p1lGi.a', 'Admin User', 'ADMIN', TRUE, TRUE);
