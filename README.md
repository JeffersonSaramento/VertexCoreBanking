# Vertex Core Banking

A REST API built with Java and Spring Boot to practice domain modeling, layered architecture, PostgreSQL persistence, and endpoint documentation in the context of a banking system.

## Project Status

Actively under development.

- [x] Initial layered architecture (`config`, `controller`, `dto`, `exception`, `mapper`, `model`, `repository`, `service`)
- [x] `Account` module (core flow integrated and persisted in PostgreSQL)
- [x] Interactive documentation with Swagger / OpenAPI
- [ ] Final fix on the `PUT` endpoint for `Account` (in progress)
- [ ] Unit and integration tests

## Tech Stack

- **Java 21**
- **Spring Boot**
- **Spring Data JPA**
- **PostgreSQL**
- **Swagger / OpenAPI**
- **Maven**

## Architecture & Design Decisions

The project follows a separation of concerns across layers to keep the codebase readable and maintainable as the domain grows:

- `config`: application configurations (including security)
- `controller`: HTTP request and response handling
- `service`: business logic and transaction management (`@Transactional`)
- `repository`: data access via Spring Data JPA
- `dto`: input/output contracts (avoiding exposing entities directly)
- `mapper`: conversion between entities and DTOs
- `exception`: centralized error handling (`GlobalExceptionHandler`)
- `model`: domain entities

## Running Locally

1. Clone the repository:
   ```bash
   git clone [https://github.com/JeffersonSaramento/VertexCoreBanking.git](https://github.com/JeffersonSaramento/VertexCoreBanking.git)