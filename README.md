# Vertex Core Banking API

> Status: In development

RESTful core banking API built with Java, Spring Boot, PostgreSQL, and Docker.

## Tech Stack
- Java & Spring Boot
- Spring Data JPA & Bean Validation (`@Valid`)
- Spring Security & Lombok
- PostgreSQL
- Docker & Docker Compose

## Implemented Features
- **Products:** full CRUD operations (`GET`, `POST`, `PUT`, `DELETE`) with `ProductMapper` DTO conversions
- **Users:** CRUD operations (`GET` with active/inactive/name/id filters, `POST`, `PUT`, soft `DELETE`), `document_number` mapping fix, and `UserMapper` DTO conversions
- **Exception Handling:** centralized `@RestControllerAdvice` (`GlobalExceptionHandler`), standardized `ErrorResponse` DTO, and domain exceptions (`ResourceNotFoundException`, `ConflictException`, `BusinessException`)

## Roadmap
- Password hashing enforcement on user creation/update
- Core banking flows (accounts & transfers)
- Automated integration and unit tests

## How to Run (Local)
1. Start the database and API containers:
   ```bash
   docker compose up -d --build