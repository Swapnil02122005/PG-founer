# PG Finder Web Application

A full-stack web application that helps students and job seekers find Paying Guest (PG) accommodations. Built with **Java Spring Boot** backend and **HTML/CSS/JavaScript** frontend.

## Features

### Student Module
- ✅ Student Registration & Login (Email/Mobile/Password)
- ✅ Search PG by Location, City, Area, Price Range, Facilities
- ✅ View PG Details (Photos, Room Availability, Rent, Facilities, Contact, Map Location)
- ✅ 5-Star Ratings & Reviews System
- ✅ Save/Favorite PG Listings
- ✅ Booking Request/Inquiry

### PG Owner Module
- ✅ Owner Registration & Login
- ✅ Add New PG Listing with all details
- ✅ Edit/Update PG Details
- ✅ Manage Bookings/Student Requests
- ✅ View Ratings & Reviews

### Admin Module (Optional)
- ✅ Manage Users (Students & Owners)
- ✅ Approve/Reject PG Listings
- ✅ Dashboard Analytics

## Tech Stack

| Layer | Technology |
|-------|------------|
| Frontend | HTML5, CSS3, JavaScript (Vanilla) |
| Backend | Java 17, Spring Boot 3.2 |
| Database | MySQL 8.0 |
| Security | Spring Security + JWT |
| Build Tool | Maven |

## Project Structure

```
pg-finder/
├── backend/                          # Spring Boot Backend
│   ├── src/
│   │   └── main/
│   │       ├── java/com/pgfinder/
│   │       │   ├── PgFinderApplication.java   # Main entry point
│   │       │   ├── config/                    # Configuration classes
│   │       │   │   ├── SecurityConfig.java
│   │       │   │   └── CorsConfig.java
│   │       │   ├── controller/                # REST Controllers
│   │       │   │   ├── AuthController.java
│   │       │   │   ├── PgListingController.java
│   │       │   │   ├── ReviewController.java
│   │       │   │   ├── BookingController.java
│   │       │   │   ├── FavoriteController.java
│   │       │   │   └── FacilityController.java
│   │       │   ├── service/                   # Business Logic
│   │       │   │   ├── AuthService.java
│   │       │   │   ├── PgListingService.java
│   │       │   │   ├── ReviewService.java
│   │       │   │   ├── BookingService.java
│   │       │   │   └── FavoriteService.java
│   │       │   ├── repository/                # JPA Repositories
│   │       │   ├── model/                     # Entity Classes
│   │       │   ├── dto/                       # Data Transfer Objects
│   │       │   └── security/                  # JWT & Security
│   │       └── resources/
│   │           └── application.properties     # App configuration
│   └── pom.xml                               # Maven dependencies
│
├── frontend/                         # Frontend Files
│   ├── css/
│   │   └── style.css                # Main stylesheet
│   ├── js/
│   │   └── app.js                   # JavaScript application
│   ├── images/                      # Image assets
│   ├── index.html                   # Home page
│   ├── search.html                  # Search page with filters
│   └── pg-details.html              # PG details page
│
├── database/
│   └── schema.sql                   # MySQL database schema
│
└── README.md                        # This file
```

## Setup Guide

### Prerequisites
1. **Java 17** or higher - [Download](https://adoptium.net/)
2. **Maven 3.8+** - [Download](https://maven.apache.org/download.cgi)
3. **MySQL 8.0** - [Download](https://dev.mysql.com/downloads/)
4. **Node.js** (optional, for live-server) - [Download](https://nodejs.org/)

### Step 1: Database Setup

1. Start MySQL server
2. Create the database and tables:
```bash
mysql -u root -p < database/schema.sql
```

Or manually run the SQL script in MySQL Workbench.

### Step 2: Backend Configuration

1. Update database credentials in `backend/src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/pg_finder
spring.datasource.username=your_username
spring.datasource.password=your_password
```

2. Update JWT secret key (for production):
```properties
jwt.secret=YourNewSecretKeyHere
```

### Step 3: Run Backend

```bash
cd backend
mvn spring-boot:run
```

Backend will start at: `http://localhost:8080`

### Step 4: Run Frontend

Option 1 - Using Live Server (VS Code extension):
1. Open `frontend` folder in VS Code
2. Right-click `index.html` → "Open with Live Server"

Option 2 - Using Python HTTP Server:
```bash
cd frontend
python -m http.server 5500
```

Option 3 - Using Node.js live-server:
```bash
npm install -g live-server
cd frontend
live-server
```

Frontend will be available at: `http://localhost:5500` or `http://127.0.0.1:5500`

## API Endpoints

### Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login user |
| GET | `/api/auth/profile` | Get current user profile |

### PG Listings
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/pg` | Get all approved PG listings |
| GET | `/api/pg/{id}` | Get PG by ID |
| POST | `/api/pg` | Create new PG (Owner only) |
| PUT | `/api/pg/{id}` | Update PG (Owner only) |
| DELETE | `/api/pg/{id}` | Delete PG (Owner only) |
| GET | `/api/pg/search?keyword=xxx` | Search by keyword |
| POST | `/api/pg/search` | Search with filters |
| GET | `/api/pg/top-rated` | Get top rated PGs |
| GET | `/api/pg/recent` | Get recently added PGs |
| GET | `/api/pg/my-listings` | Get owner's listings |

### Reviews
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/reviews/pg/{pgId}` | Get reviews for a PG |
| POST | `/api/reviews` | Create review |
| PUT | `/api/reviews/{id}` | Update review |
| DELETE | `/api/reviews/{id}` | Delete review |

### Bookings
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/bookings` | Create booking request |
| GET | `/api/bookings/{id}` | Get booking by ID |
| GET | `/api/bookings/my-bookings` | Get student's bookings |
| GET | `/api/bookings/received` | Get owner's received bookings |
| PUT | `/api/bookings/{id}/status` | Update booking status |
| PUT | `/api/bookings/{id}/cancel` | Cancel booking |

### Favorites
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/favorites` | Get user's favorites |
| POST | `/api/favorites/{pgId}` | Add to favorites |
| DELETE | `/api/favorites/{pgId}` | Remove from favorites |

### Facilities
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/facilities` | Get all facilities |

## Default Admin Credentials

After running the database schema:
- **Email:** admin@pgfinder.com
- **Password:** admin123

## Sample API Requests

### Register a Student
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "John Doe",
    "email": "john@example.com",
    "mobile": "9876543210",
    "password": "password123",
    "userRole": "STUDENT"
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

### Create PG Listing (Owner)
```bash
curl -X POST http://localhost:8080/api/pg \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "pgName": "Sunshine PG",
    "description": "Comfortable PG near IT Park",
    "address": "123 Main Street",
    "city": "Bangalore",
    "area": "Whitefield",
    "state": "Karnataka",
    "pricePerMonth": 8000,
    "pgType": "COED",
    "totalRooms": 10,
    "availableRooms": 5,
    "facilityIds": [1, 2, 3]
  }'
```

## Troubleshooting

### CORS Issues
If you see CORS errors, ensure the frontend URL is added to:
```properties
app.cors.allowed-origins=http://localhost:5500,http://127.0.0.1:5500
```

### Database Connection Issues
- Ensure MySQL is running
- Check credentials in `application.properties`
- Verify the database `pg_finder` exists

### JWT Token Expired
- Token expires after 24 hours by default
- Login again to get a new token

## Future Enhancements

- [ ] AI PG Recommendation System
- [ ] Real-time Chat between Student & Owner
- [ ] Fraud Detection / Verification Badge
- [ ] Nearby PG Suggestions using Google Maps
- [ ] Email/SMS Notifications
- [ ] Payment Integration

## License

This project is for educational purposes.

## Author

Built with ❤️ using Spring Boot and JavaScript.
