# Vertex Core Banking API

> Status: In development

RESTful core banking API built with Java, Spring Boot, PostgreSQL, and Docker.

## Tech Stack
- Java & Spring Boot
- Spring Data JPA & Bean Validation
- Lombok
- PostgreSQL
- Docker & Docker Compose

## Implemented Features
- **Products:** full CRUD operations (`GET`, `POST`, `PUT`, `DELETE`)
- **Users:** entity, DTOs, and initial service/mapping (`findAll`, `createUser`)

## Roadmap
- Custom exception handling for product and user operations
- Complete user management (`PUT`, `DELETE`, status filters, password hashing)
- Core banking flows (accounts & transfers)
- Input validation (`@Valid`) and automated tests

## How to Run (Local)
1. Start the database and API containers:
   ```bash
   docker compose up -d --build