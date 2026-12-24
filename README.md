# Vertex Core Banking API

> Status: In development

RESTful core banking API built with Java, Spring Boot, PostgreSQL, and Docker.

## Tech Stack
- Java & Spring Boot
- Spring Data JPA
- PostgreSQL
- Docker & Docker Compose

## Implemented Features
- **Products:** full CRUD operations (`GET`, `POST`, `PUT`, `DELETE`)

## Roadmap
- Custom exception handling for product operations
- User management and core banking flows (accounts & transfers)
- Input validation and automated tests

## How to Run (Local)
1. Start the database and API containers:
   ```bash
   docker compose up -d --build