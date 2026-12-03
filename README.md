# itShop — E-Commerce Web Application

A full-stack web application for an online store built with Java and Spring Boot. The project implements product catalog management, user registration and authentication, role-based access control, and profile editing.

## Tech Stack
* Backend: Java 22, Spring Boot, Spring Security, Spring Data JPA / Hibernate
* Frontend: Thymeleaf, HTML5, CSS3
* Database: MySQL
* Build Tool: Maven

## Key Features
* User Authentication & Authorization: Secure registration and login using Spring Security with password encryption (BCryptPasswordEncoder).
* Role-Based Access: Support for USER, ADMIN, and REDACTOR roles.
* **User Cabinet (/user):** Authenticated users can update their profile details and role settings.
* Product Management: Viewing product catalog, viewing individual item details, and adding new products to the store.

## Getting Started

### Prerequisites
* JDK 22 (or compatible)
* MySQL Server (e.g., via MAMP)
* Maven

### Database Setup
1. Start your MySQL server.
2. Create a new database named spring_db:
   `sql
   CREATE DATABASE spring_db;
