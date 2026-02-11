# User Management System

A full-stack User Management application built using Spring Boot (Backend) and React (Frontend).  
The application allows users to be created, listed, and imported via CSV with a focus on clean architecture, security, validation, and production-ready practices.

---

## Overview

This project was developed as part of a coding assessment.  
Beyond basic functionality, additional improvements were implemented to ensure the application follows production-level backend standards within the given scope.

The system includes:

- User creation
- User listing
- CSV-based bulk user import
- Secure password handling using BCrypt
- Input validation using DTOs
- Centralized exception handling

---

## Features

### Backend (Spring Boot)

- RESTful APIs for managing users
- Secure password storage using BCrypt hashing
- DTO-based request handling
- Bean Validation for input validation
- Global exception handling for consistent API responses
- Explicit Spring Security configuration
- CSV import with:
  - Row-level validation
  - Skipping invalid records
  - Partial failure handling
  - Safe processing without breaking the system

### Frontend (React)

- UI to create a new user
- Table view to display existing users
- CSV file upload functionality
- Integrated with backend APIs
- Handles validation and error responses properly

---

## Technology Stack

### Backend
- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- PostgreSQL
- Maven

### Frontend
- React
- JavaScript
- HTML / CSS

---

## Database Schema

Table: users

Columns:
- id (Primary Key, Auto-generated)
- username (String)
- password (Encrypted using BCrypt)

Passwords are never stored in plain text.

---

## API Endpoints

GET /api/users  
Fetch all users.

POST /api/users  
Create a new user.

POST /api/users/import  
Import users via CSV file.

---

## CSV Format

The CSV file should follow this structure:

username,password  
john,secret123  
alice,password456  

### CSV Processing Behavior

- Invalid rows are skipped
- Valid users are stored successfully
- Import continues even if some rows fail
- Response indicates success and failure counts

---

## Running the Application

### Backend

cd backend  
mvn spring-boot:run  

Backend URL:
http://localhost:8080

---

### Frontend

cd frontend  
npm install  
npm start  

Frontend URL:
http://localhost:3000

---

## Production Readiness (Scope-Based)

This application is production-ready within the scope of the assignment and includes:

- Secure password encryption
- Clean separation of layers
- Input validation
- Centralized error handling
- Safe CSV processing
- Explicit security configuration

For enterprise deployment, authentication (JWT/OAuth), logging, monitoring, CI/CD pipelines, and containerization can be added as required.

---

Prateek Gautam
