# Pet Management REST API

A simple Spring Boot 3.5 application to manage pets via RESTful APIs.  
The project demonstrates clean architecture, DTO mapping with MapStruct, in-memory persistence, validation, exception handling, testing, and optional security.

---

## Table of Contents
1. [Features](#features)
2. [Technology Stack](#technology-stack)
8. [Security](#security)

---

## Features
- CRUD operations for `Pet` entity
- DTOs for request/response using MapStruct
- In-memory repository (mocked database)
- Validation of inputs 
- Global exception handling with `@RestControllerAdvice`
- Unit and integration tests
- Optional basic security with roles (`USER`, `ADMIN`)
- Prepared for future migration to NoSQL databases

---

## Technology Stack
- Java 17+
- Spring Boot 3.5
    - Spring Web
    - Spring Security
    - Spring Boot Test
    - OpenAPI
- MapStruct for DTO mapping
- Lombok for boilerplate reduction
- JUnit 5 + Mockito for testing

---
## Security

Basic authentication (HTTP Basic)

- In-memory users:

  - user / password → role USER

  - admin / password → role ADMIN
