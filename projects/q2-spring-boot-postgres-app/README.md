# Q2 Project: Spring Boot & PostgreSQL Backend App

**Goal:** Build a production-style, database-backed REST backend using Spring Boot and PostgreSQL. This is a centerpiece backend portfolio project—focus on clean APIs, relational schema design, query indexing, transactions, and automated tests.

## Tech Stack
- Java 17+ & Spring Boot (Web, Validation, Data JPA / JDBC)
- PostgreSQL + Flyway or Liquibase migrations
- Docker & Docker Compose (local PostgreSQL)
- Maven or Gradle, JUnit 5, Testcontainers (or integration profile)
- GitHub Actions CI

## 1. Requirements and Scope
- [ ] Pick a concrete domain with real relational workflows (e.g., issue/study tracker API, expense splitter, or booking service)
- [ ] Define user stories, REST endpoints (CRUD, filtering/pagination, status transitions), and validation rules
- [ ] Define error response format (consistent problem/error JSON + proper `400`/`404`/`409` status codes)

## 2. Architecture / Design Notes
- [ ] Draw ER diagram and normalized PostgreSQL schema (3NF, foreign keys, unique constraints, indexes)
- [ ] Document layered structure (`controller` -> `service` -> `repository` -> `entity/dto`)
- [ ] Identify transactional boundaries (`@Transactional`), concurrency risks (e.g., double-booking/race conditions), and key `EXPLAIN ANALYZE` query plans

## 3. Implementation
- [ ] Set up Spring Boot project + `docker-compose.yml` for PostgreSQL
- [ ] Add Flyway/Liquibase migrations for tables, constraints, and indexes
- [ ] Implement REST controllers, request/response DTOs, Jakarta validation, and global `@RestControllerAdvice` exception handling
- [ ] Implement service layer business logic, pagination, and custom repository queries

## 4. Unit Tests
- [ ] Write JUnit 5 + Mockito unit tests for service business rules and edge cases
- [ ] Write Spring Boot integration tests (`@WebMvcTest` / `@SpringBootTest` against PostgreSQL) verifying migrations, constraints, and HTTP status codes

## 5. Setup Instructions
_Fill in once code is added:_
- Prerequisites (Java 17+, Docker)
- Environment variables / `application.yml` configuration (no real secrets committed)
- Start DB (`docker compose up -d`), run migrations & app, and sample `curl` requests

## 6. Demo and Lessons Learned
- [ ] Record Q2 walkthrough video (ER schema, API demo, `EXPLAIN` index optimization, tests)
- [ ] Document schema changes, N+1 query fixes, and backend engineering lessons learned
