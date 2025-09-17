# Travel Management System

A comprehensive Spring Boot 3.x application for managing travel trips, destinations, and expenses with JWT authentication.

## Features

- **User Authentication**: JWT-based authentication with registration and login
- **Trip Management**: Create, read, update, and delete travel trips
- **Destination Management**: Manage destinations within trips
- **Expense Tracking**: Track and categorize travel expenses
- **Security**: Spring Security with JWT tokens
- **CORS Support**: Configured for React frontend integration
- **Database**: PostgreSQL with JPA/Hibernate
- **Validation**: Bean validation for request/response objects

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security**
- **Spring Data JPA**
- **PostgreSQL**
- **JWT (JSON Web Tokens)**
- **Maven**
- **Bean Validation**

## Project Structure

```
src/main/java/com/travetica/
├── TravelManagementSystemApplication.java
├── config/
│   └── CorsConfig.java
├── controller/
│   ├── AuthController.java
│   ├── DestinationController.java
│   ├── ExpenseController.java
│   ├── PublicController.java
│   └── TripController.java
├── dto/
│   ├── DestinationDto.java
│   ├── ExpenseDto.java
│   ├── JwtResponse.java
│   ├── LoginRequest.java
│   ├── RegisterRequest.java
│   └── TripDto.java
├── entity/
│   ├── Destination.java
│   ├── Expense.java
│   ├── Trip.java
│   └── User.java
├── repository/
│   ├── DestinationRepository.java
│   ├── ExpenseRepository.java
│   ├── TripRepository.java
│   └── UserRepository.java
├── security/
│   ├── JwtAuthenticationFilter.java
│   ├── JwtUtil.java
│   └── SecurityConfig.java
└── service/
    ├── AuthService.java
    ├── DestinationService.java
    ├── ExpenseService.java
    ├── TripService.java
    └── UserDetailsServiceImpl.java
```

## Setup Instructions

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- PostgreSQL 12 or higher

### Database Setup

1. Create a PostgreSQL database:
```sql
CREATE DATABASE travel_management_dev;
CREATE DATABASE travel_management_prod;
```

2. Update the database credentials in `application-dev.yml` and `application-prod.yml` if needed.

### Running the Application

1. **Development Mode**:
```bash
mvn spring-boot:run
```

2. **Production Mode**:
```bash
mvn clean package
java -jar target/travel-management-system-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

The application will start on `http://localhost:8080`

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login and get JWT token

### Public
- `GET /api/public/health` - Health check
- `GET /api/public/info` - API information

### Trips (Protected)
- `GET /api/trips` - Get all trips
- `GET /api/trips/{id}` - Get trip by ID
- `GET /api/trips/user/{userId}` - Get trips by user ID
- `POST /api/trips` - Create new trip
- `PUT /api/trips/{id}` - Update trip
- `DELETE /api/trips/{id}` - Delete trip

### Destinations (Protected)
- `GET /api/destinations` - Get all destinations
- `GET /api/destinations/{id}` - Get destination by ID
- `GET /api/destinations/trip/{tripId}` - Get destinations by trip ID
- `POST /api/destinations/trip/{tripId}` - Create new destination
- `PUT /api/destinations/{id}` - Update destination
- `DELETE /api/destinations/{id}` - Delete destination

### Expenses (Protected)
- `GET /api/expenses` - Get all expenses
- `GET /api/expenses/{id}` - Get expense by ID
- `GET /api/expenses/trip/{tripId}` - Get expenses by trip ID
- `POST /api/expenses/trip/{tripId}` - Create new expense
- `PUT /api/expenses/{id}` - Update expense
- `DELETE /api/expenses/{id}` - Delete expense

## Authentication

The API uses JWT tokens for authentication. Include the token in the Authorization header:

```
Authorization: Bearer <your-jwt-token>
```

## Configuration

### Development Environment
- Database: `travel_management_dev`
- JWT Secret: `mySecretKey123456789012345678901234567890`
- CORS Origins: `http://localhost:3000,http://localhost:3001`

### Production Environment
- Use environment variables for sensitive configuration
- Set `DATABASE_URL`, `DATABASE_USERNAME`, `DATABASE_PASSWORD`
- Set `JWT_SECRET` for production
- Set `CORS_ALLOWED_ORIGINS` for your frontend domain

## Security Features

- JWT-based authentication
- Password encryption with BCrypt
- CORS configuration for frontend integration
- Method-level security with `@PreAuthorize`
- Input validation with Bean Validation

## Development Notes

- The application uses `create-drop` for development (data will be lost on restart)
- Use `validate` for production to prevent schema changes
- All entities include audit fields (created_at, updated_at)
- JWT tokens expire after 24 hours by default

## Testing

Run tests with:
```bash
mvn test
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License.
