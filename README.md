# 🧠 Task Management Backend API (Spring Boot + JWT)

## 🧾 Overview

This is a RESTful backend API for a Task Management application built using **Spring Boot**.  

It provides secure authentication using JWT and supports task creation, updates, pagination, and offline sync capabilities for mobile clients.

The API is designed with a layered architecture and supports user-specific task management.

---

## 🎯 Features

### 🔐 Authentication
- User registration
- User login
- JWT token generation
- Secure API access using Bearer token

### 📋 Task Management
- Create task
- Update task status and remarks
- Partial updates
- User-specific tasks
- Pagination support
- Last updated timestamp tracking

### 🔄 Offline Sync Support
- Fetch tasks updated after last sync
- Bulk sync endpoint for offline updates
- Supports mobile offline-first architecture

---

## 🏗 Architecture

The application follows a layered architecture:

Controller → Service → Repository → Database  

### Layers

- Controller → Handles HTTP requests
- Service → Business logic
- Repository → Database interaction
- Entity → Database models
- DTO → Request/response models
- Config → JWT and security configuration
- Exception → Global exception handling

---

## 🛠 Tech Stack

- Java 17
- Spring Boot
- Spring Security
- JWT Authentication
- Spring Data JPA
- Hibernate
- MySQL / H2
- Maven

---
