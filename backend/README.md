# Hospital Management System - Backend

Spring Boot backend application for Hospital Management System.

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MongoDB 4.4+

## Setup

1. Install MongoDB and ensure it's running on `localhost:27017`

2. Update `application.properties` with your MongoDB connection string if needed

3. Update JWT secret in `application.properties`:
   ```
   jwt.secret=your-secret-key-here-change-in-production-use-a-long-random-string
   ```
   Note: For production, use a strong, randomly generated secret key (at least 256 bits).

4. Build the project:
   ```bash
   mvn clean install
   ```

5. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The API will be available at `http://localhost:8080/api`

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login and get JWT token

### Patients
- `GET /api/patients` - Get all patients
- `GET /api/patients/{id}` - Get patient by ID
- `POST /api/patients` - Create a new patient
- `PUT /api/patients/{id}` - Update patient
- `DELETE /api/patients/{id}` - Delete patient

### Doctors
- `GET /api/doctors` - Get all doctors
- `GET /api/doctors/{id}` - Get doctor by ID
- `POST /api/doctors` - Create a new doctor
- `PUT /api/doctors/{id}` - Update doctor
- `DELETE /api/doctors/{id}` - Delete doctor

### Appointments
- `GET /api/appointments` - Get all appointments
- `GET /api/appointments/{id}` - Get appointment by ID
- `POST /api/appointments` - Create a new appointment
- `PUT /api/appointments/{id}` - Update appointment
- `DELETE /api/appointments/{id}` - Delete appointment

### Billing
- `GET /api/billing` - Get all bills
- `GET /api/billing/{id}` - Get bill by ID
- `POST /api/billing` - Create a new bill
- `PUT /api/billing/{id}` - Update bill
- `DELETE /api/billing/{id}` - Delete bill

### Dashboard
- `GET /api/dashboard/stats` - Get dashboard statistics

## Security

All endpoints except `/api/auth/**` require JWT authentication. Include the token in the Authorization header:
```
Authorization: Bearer <your-jwt-token>
```

