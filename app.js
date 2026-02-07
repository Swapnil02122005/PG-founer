/**
 * PG Finder - Main JavaScript Application
 * Handles API calls, authentication, and UI interactions
 */

// API Configuration
const API_BASE_URL = 'http://localhost:8080/api';

// Current user state
let currentUser = null;
let authToken = null;

// =====================================================
// Authentication Functions
// =====================================================

/**
 * Initialize app on page load
 */
function initApp() {
    // Check for stored token
    authToken = localStorage.getItem('authToken');
    const userData = localStorage.getItem('userData');
    
    if (authToken && userData) {
        currentUser = JSON.parse(userData);
        updateAuthUI();
    }
    
    // Load initial data based on current page
    const currentPage = document.body.dataset.page;
    if (currentPage === 'home') {
        loadRecentPGs();
        loadTopRatedPGs();
    } else if (currentPage === 'search') {
        loadAllPGs();
    }
}

/**
 * Register new user
 */
async function register(event) {
    event.preventDefault();
    
    const formData = {
        fullName: document.getElementById('reg-name').value,
        email: document.getElementById('reg-email').value,
        mobile: document.getElementById('reg-mobile').value,
        password: document.getElementById('reg-password').value,
        userRole: document.getElementById('reg-role').value,
        city: document.getElementById('reg-city')?.value || ''
    };
    
    try {
        const response = await fetch(`${API_BASE_URL}/auth/register`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(formData)
        });
        
        const data = await response.json();
        
        if (data.success) {
            // Store token and user data
            authToken = data.data.token;
            currentUser = {
                id: data.data.userId,
                email: data.data.email,
                fullName: data.data.fullName,
                userRole: data.data.userRole
            };
            
            localStorage.setItem('authToken', authToken);
            localStorage.setItem('userData', JSON.stringify(currentUser));
            
            showAlert('Registration successful!', 'success');
            closeModal('registerModal');
            updateAuthUI();
            
            // Redirect based on role
            if (currentUser.userRole === 'OWNER') {
                window.location.href = 'owner-dashboard.html';
            }
        } else {
            showAlert(data.message, 'error');
        }
    } catch (error) {
        showAlert('Registration failed. Please try again.', 'error');
        console.error('Registration error:', error);
    }
}

/**
 * Login user
 */
async function login(event) {
    event.preventDefault();
    
    const formData = {
        email: document.getElementById('login-email').value,
        password: document.getElementById('login-password').value
    };
    
    try {
        const response = await fetch(`${API_BASE_URL}/auth/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(formData)
        });
        
        const data = await response.json();
        
        if (data.success) {
            authToken = data.data.token;
            currentUser = {
                id: data.data.userId,
                email: data.data.email,
                fullName: data.data.fullName,
                userRole: data.data.userRole
            };
            
            localStorage.setItem('authToken', authToken);
            localStorage.setItem('userData', JSON.stringify(currentUser));
            
            showAlert('Login successful!', 'success');
            closeModal('loginModal');
            updateAuthUI();
            
            // Redirect based on role
            if (currentUser.userRole === 'OWNER') {
                window.location.href = 'owner-dashboard.html';
            } else if (currentUser.userRole === 'ADMIN') {
                window.location.href = 'admin-dashboard.html';
            }
        } else {
            showAlert(data.message, 'error');
        }
    } catch (error) {
        showAlert('Login failed. Please try again.', 'error');
        console.error('Login error:', error);
    }
}

/**
 * Logout user
 */
function logout() {
    authToken = null;
    currentUser = null;
    localStorage.removeItem('authToken');
    localStorage.removeItem('userData');
    updateAuthUI();
    window.location.href = 'index.html';
}

/**
 * Update UI based on authentication state
 */
function updateAuthUI() {
    const authButtons = document.getElementById('auth-buttons');
    const userMenu = document.getElementById('user-menu');
    
    if (currentUser) {
        if (authButtons) authButtons.classList.add('hidden');
        if (userMenu) {
            userMenu.classList.remove('hidden');
            const userName = userMenu.querySelector('.user-name');
            if (userName) userName.textContent = currentUser.fullName;
        }
    } else {
        if (authButtons) authButtons.classList.remove('hidden');
        if (userMenu) userMenu.classList.add('hidden');
    }
}

// =====================================================
// PG Listing Functions
// =====================================================

/**
 * Load all approved PG listings
 */
async function loadAllPGs() {
    try {
        const response = await fetch(`${API_BASE_URL}/pg`);
        const data = await response.json();
        
        if (data.success) {
            displayPGCards(data.data, 'pg-listings');
        }
    } catch (error) {
        console.error('Error loading PGs:', error);
    }
}

/**
 * Load recently added PGs
 */
async function loadRecentPGs() {
    try {
        const response = await fetch(`${API_BASE_URL}/pg/recent?limit=6`);
        const data = await response.json();
        
        if (data.success) {
            displayPGCards(data.data, 'recent-pgs');
        }
    } catch (error) {
        console.error('Error loading recent PGs:', error);
    }
}

/**
 * Load top rated PGs
 */
async function loadTopRatedPGs() {
    try {
        const response = await fetch(`${API_BASE_URL}/pg/top-rated?limit=6`);
        const data = await response.json();
        
        if (data.success) {
            displayPGCards(data.data, 'top-rated-pgs');
        }
    } catch (error) {
        console.error('Error loading top rated PGs:', error);
    }
}

/**
 * Search PG listings
 */
async function searchPGs(event) {
    event.preventDefault();
    
    const keyword = document.getElementById('search-keyword').value;
    const city = document.getElementById('search-city').value;
    
    try {
        let url = `${API_BASE_URL}/pg/search`;
        if (keyword) {
            url += `?keyword=${encodeURIComponent(keyword)}`;
        }
        
        const response = await fetch(url);
        const data = await response.json();
        
        if (data.success) {
            displayPGCards(data.data, 'search-results');
        }
    } catch (error) {
        console.error('Search error:', error);
    }
}

/**
 * Display PG cards in container
 */
function displayPGCards(pgList, containerId) {
    const container = document.getElementById(containerId);
    if (!container) return;
    
    if (!pgList || pgList.length === 0) {
        container.innerHTML = '<p class="text-center">No PG listings found.</p>';
        return;
    }
    
    container.innerHTML = pgList.map(pg => `
        <div class="pg-card" onclick="viewPGDetails(${pg.id})">
            <div class="pg-card-image">
                <img src="${pg.primaryImageUrl || 'images/placeholder-pg.jpg'}" alt="${pg.pgName}">
                <span class="pg-card-badge">${pg.pgType}</span>
                <button class="pg-card-favorite" onclick="event.stopPropagation(); toggleFavorite(${pg.id})">
                    <i class="fas fa-heart"></i>
                </button>
            </div>
            <div class="pg-card-body">
                <h3 class="pg-card-title">${pg.pgName}</h3>
                <p class="pg-card-location">
                    <i class="fas fa-map-marker-alt"></i>
                    ${pg.area}, ${pg.city}
                </p>
                <div class="pg-card-rating">
                    <span class="stars">${generateStars(pg.averageRating || 0)}</span>
                    <span class="rating-text">(${pg.totalReviews || 0} reviews)</span>
                </div>
                <div class="pg-card-facilities">
                    ${(pg.facilities || []).slice(0, 3).map(f => 
                        `<span class="facility-tag">${f.name}</span>`
                    ).join('')}
                </div>
                <div class="pg-card-footer">
                    <div class="pg-card-price">
                        ₹${pg.pricePerMonth.toLocaleString()} <span>/month</span>
                    </div>
                    <button class="btn btn-sm btn-primary">View Details</button>
                </div>
            </div>
        </div>
    `).join('');
}

/**
 * Generate star rating HTML
 */
function generateStars(rating) {
    const fullStars = Math.floor(rating);
    const halfStar = rating % 1 >= 0.5;
    const emptyStars = 5 - fullStars - (halfStar ? 1 : 0);
    
    let stars = '';
    for (let i = 0; i < fullStars; i++) stars += '<i class="fas fa-star"></i>';
    if (halfStar) stars += '<i class="fas fa-star-half-alt"></i>';
    for (let i = 0; i < emptyStars; i++) stars += '<i class="far fa-star"></i>';
    
    return stars;
}

/**
 * View PG details
 */
function viewPGDetails(pgId) {
    window.location.href = `pg-details.html?id=${pgId}`;
}

/**
 * Toggle favorite
 */
async function toggleFavorite(pgId) {
    if (!currentUser) {
        showModal('loginModal');
        return;
    }
    
    try {
        const response = await fetch(`${API_BASE_URL}/favorites/${pgId}`, {
            method: 'POST',
            headers: {
                'Authorization': `Bearer ${authToken}`,
                'Content-Type': 'application/json'
            }
        });
        
        const data = await response.json();
        showAlert(data.message, data.success ? 'success' : 'error');
    } catch (error) {
        console.error('Favorite error:', error);
    }
}

// =====================================================
// Review Functions
// =====================================================

/**
 * Load reviews for a PG
 */
async function loadReviews(pgId) {
    try {
        const response = await fetch(`${API_BASE_URL}/reviews/pg/${pgId}`);
        const data = await response.json();
        
        if (data.success) {
            displayReviews(data.data);
        }
    } catch (error) {
        console.error('Error loading reviews:', error);
    }
}

/**
 * Display reviews
 */
function displayReviews(reviews) {
    const container = document.getElementById('reviews-container');
    if (!container) return;
    
    if (!reviews || reviews.length === 0) {
        container.innerHTML = '<p>No reviews yet. Be the first to review!</p>';
        return;
    }
    
    container.innerHTML = reviews.map(review => `
        <div class="review-card">
            <div class="review-header">
                <div class="review-avatar">${review.userName.charAt(0).toUpperCase()}</div>
                <div class="review-info">
                    <h4>${review.userName}</h4>
                    <div class="stars">${generateStars(review.rating)}</div>
                    <span class="date">${new Date(review.createdAt).toLocaleDateString()}</span>
                </div>
            </div>
            <p class="review-text">${review.reviewText || ''}</p>
        </div>
    `).join('');
}

/**
 * Submit review
 */
async function submitReview(event) {
    event.preventDefault();
    
    if (!currentUser) {
        showModal('loginModal');
        return;
    }
    
    const pgId = new URLSearchParams(window.location.search).get('id');
    const formData = {
        pgId: parseInt(pgId),
        rating: parseInt(document.getElementById('review-rating').value),
        reviewText: document.getElementById('review-text').value
    };
    
    try {
        const response = await fetch(`${API_BASE_URL}/reviews`, {
            method: 'POST',
            headers: {
                'Authorization': `Bearer ${authToken}`,
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(formData)
        });
        
        const data = await response.json();
        
        if (data.success) {
            showAlert('Review submitted successfully!', 'success');
            document.getElementById('review-form').reset();
            loadReviews(pgId);
        } else {
            showAlert(data.message, 'error');
        }
    } catch (error) {
        showAlert('Failed to submit review.', 'error');
        console.error('Review error:', error);
    }
}

// =====================================================
// Booking Functions
// =====================================================

/**
 * Create booking request
 */
async function createBooking(pgId) {
    if (!currentUser) {
        showModal('loginModal');
        return;
    }
    
    const moveInDate = document.getElementById('move-in-date')?.value;
    const message = document.getElementById('booking-message')?.value;
    
    try {
        const response = await fetch(`${API_BASE_URL}/bookings`, {
            method: 'POST',
            headers: {
                'Authorization': `Bearer ${authToken}`,
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                pgId: pgId,
                moveInDate: moveInDate || null,
                message: message || ''
            })
        });
        
        const data = await response.json();
        
        if (data.success) {
            showAlert('Booking request sent successfully!', 'success');
            closeModal('bookingModal');
        } else {
            showAlert(data.message, 'error');
        }
    } catch (error) {
        showAlert('Failed to create booking.', 'error');
        console.error('Booking error:', error);
    }
}

// =====================================================
// Utility Functions
// =====================================================

/**
 * Show modal
 */
function showModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) modal.classList.add('active');
}

/**
 * Close modal
 */
function closeModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) modal.classList.remove('active');
}

/**
 * Show alert message
 */
function showAlert(message, type = 'info') {
    const alertContainer = document.getElementById('alert-container') || document.body;
    
    const alert = document.createElement('div');
    alert.className = `alert alert-${type}`;
    alert.textContent = message;
    
    alertContainer.prepend(alert);
    
    setTimeout(() => alert.remove(), 5000);
}

/**
 * API request helper with authentication
 */
async function apiRequest(endpoint, options = {}) {
    const headers = {
        'Content-Type': 'application/json',
        ...options.headers
    };
    
    if (authToken) {
        headers['Authorization'] = `Bearer ${authToken}`;
    }
    
    try {
        const response = await fetch(`${API_BASE_URL}${endpoint}`, {
            ...options,
            headers
        });
        
        return await response.json();
    } catch (error) {
        console.error('API Error:', error);
        throw error;
    }
}

// Initialize app when DOM is ready
document.addEventListener('DOMContentLoaded', initApp);

// Close modal when clicking outside
document.addEventListener('click', (e) => {
    if (e.target.classList.contains('modal-overlay')) {
        e.target.classList.remove('active');
    }
});
