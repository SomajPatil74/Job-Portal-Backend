# 🚀 Job Portal Backend System

A secure RESTful Job Portal backend built using **Spring Boot**, implementing **JWT Authentication** and **Role-Based Access Control (RBAC)**.

This project demonstrates real-world backend development concepts including layered architecture, DTO pattern, enum-based roles, and global exception handling.

---

## 📌 Project Overview

The system allows:

- 👤 Users to register, login, browse jobs, and apply
- 🛡 Admins to create jobs, view applicants, and update application status
- 🔐 Secure API access using JWT tokens
- 🎯 Role-based authorization (ADMIN / USER)

The project follows industry best practices and clean architecture principles.

---

## 🛠 Technologies Used

- Java 21
- Spring Boot
- Spring Security
- JWT (JSON Web Token)
- Spring Data JPA
- Hibernate
- MySQL 8
- Maven
- Postman
- Git & GitHub

---

## 🧠 Architecture

```
Client (Postman)
        ↓
Controller
        ↓
Service
        ↓
Repository
        ↓
Database
```

Security Layer:

```
Request → JWT Filter → SecurityConfig → Controller
```

---

## 📦 Project Structure

```
com.somaj.jobportal
│
├── controller     # Handles HTTP requests
├── service        # Business logic layer
├── repository     # Database access layer (JPA)
├── entity         # Database entities
├── dto            # Data Transfer Objects
├── security       # JWT & Spring Security config
├── exception      # Global exception handling
└── config         # Configuration classes
```

---

## 🔐 Security Features

- JWT Authentication
- Role-Based Authorization
- Enum-based Role management
- Password encryption using BCrypt
- Global Exception Handling
- DTO-based secure responses (password hidden)

---

## 🔄 API Endpoints

### 🔓 Public

POST `/auth/register`  
POST `/auth/login`

---

### 🛡 Admin Endpoints (Bearer Token Required)

POST `/jobs`  
GET `/applications/job/{jobId}`  
PUT `/applications/{id}/status?status=ACCEPTED`  
PUT `/applications/{id}/status?status=REJECTED`

---

### 👤 User Endpoints (Bearer Token Required)

GET `/jobs`  
POST `/applications/{jobId}`  

---

## 🗄 Database Setup

Create database:

```sql
CREATE DATABASE jobportal;
```

Update your `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/jobportal
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

---

## ▶️ Run Project

```
mvn spring-boot:run
```

Or run from IDE.

---

## 📈 Features Implemented

- User Registration & Login
- JWT Token Generation
- Role-Based Access (ADMIN / USER)
- Add Job (Admin)
- Apply to Job (User)
- Application Status Tracking (PENDING / ACCEPTED / REJECTED)
- Duplicate Application Prevention
- DTO Pattern Implementation
- Enum Role Implementation
- Global Exception Handling

---

## 🎯 Learning Outcomes

- Spring Security Configuration
- JWT Authentication Flow
- Layered Architecture Design
- REST API Development
- Exception Handling Best Practices
- Clean Code Structure

---

## 👨‍💻 Author

Somaj Patil  
Backend Developer | Java | Spring Boot

---

⭐ If you found this project useful, give it a star!
