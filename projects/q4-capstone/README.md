# Q4 Project: Capstone

**Goal:** Combine backend engineering, PostgreSQL, automated unit/integration tests, Docker containerization, and a CI pipeline into one polished capstone project with clear documentation and a short demo video.

## Tech Stack
- Java 17+ & Spring Boot
- PostgreSQL + migrations
- Docker & Docker Compose
- JUnit 5 (unit + integration tests)
- GitHub Actions CI

## 1. Requirements and Scope
- [ ] Define the user problem, core workflows, and MVP feature list
- [ ] Define API endpoints, auth/validation requirements, and non-functional targets

## 2. Architecture / Design Notes
- [ ] Include system architecture diagram, database ER schema, and API contract
- [ ] Document caching, rate limiting, or async/queue design choices (applying System Design notes)

## 3. Implementation
- [ ] Implement backend services, persistence layer, and migrations
- [ ] Containerize app (`Dockerfile`) and full local stack (`docker-compose.yml`)
- [ ] Configure GitHub Actions CI to build, test, and verify Docker build on PRs

## 4. Unit Tests
- [ ] Write comprehensive JUnit 5 unit tests for domain/service logic
- [ ] Write end-to-end API integration tests covering auth, persistence, and failure cases

## 5. Setup Instructions
_Fill in once code is added:_
- One-command local run (`docker compose up --build`)
- Running the full test suite and inspecting logs/health endpoints

## 6. Demo and Lessons Learned
- [ ] Record final capstone demo video (architecture + live Dockerized walkthrough)
- [ ] Write retrospective: trade-offs made, bottlenecks found, and year-end takeaways
