# Vehicle Service Management System

## About the Project

This project is a backend application developed using Spring Boot and MySQL for managing vehicle service operations. The system helps maintain customer information, vehicle details, service bookings, service history, mechanic records, and invoices.

The project follows a layered architecture using Controller, Service, and Repository layers to keep the code organized and maintainable.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- Postman
- Git & GitHub

## Features

### Customer Management
- Add new customers
- View customer details
- Update customer information
- Delete customers

### Vehicle Management
- Register vehicles
- View vehicle information
- Update vehicle details
- Delete vehicles

### Mechanic Management
- Add and manage mechanics
- View mechanic details

### Service Booking
- Create service bookings
- Update booking status
- View booking history

### Service Records
- Store service details
- Maintain vehicle service history
- Track service costs

### Invoice Management
- Generate invoices
- View invoice details
- Track payment status

## Project Structure

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
MySQL Database
```

## Database

Database Name:

```sql
VehicalServiceDB
```

## API Modules

- Customer API
- Vehicle API
- Mechanic API
- Service Booking API
- Service Record API
- Invoice API

All modules support basic CRUD operations through REST APIs.

## What I Learned

While developing this project, I gained practical experience in:

- Building REST APIs using Spring Boot
- Using Spring Data JPA for database operations
- Implementing layered architecture
- Working with MySQL databases
- Testing APIs using Postman
- Managing projects with Git and GitHub

## Future Improvements

- DTO implementation
- Validation using Bean Validation
- Global Exception Handling
- Swagger API Documentation
- Spring Security with JWT Authentication

## Author

Jaswanth K Kumaran
