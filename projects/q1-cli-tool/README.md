# Q1 Project: Java CLI Tool

**Goal:** Build a well-structured command-line tool or small terminal game in Java 17+, complete with unit tests, clean CLI argument handling, and CI.

## Tech Stack
- Java 17+
- Maven or Gradle
- JUnit 5
- Git & GitHub Actions

## 1. Requirements and Scope
- [ ] Define the CLI problem (e.g., personal study tracker CLI, habit/flashcard runner, or terminal puzzle game)
- [ ] List supported subcommands, flags, exit codes, and local file persistence format (JSON/CSV)
- [ ] Define explicit v1 non-goals so scope fits inside Q1

## 2. Architecture / Design Notes
- [ ] Separate CLI parsing, domain logic, and file storage into distinct packages/classes
- [ ] Document data models, error handling strategy, and edge cases (missing files, invalid arguments)

## 3. Implementation
- [ ] Initialize Maven/Gradle project with Java 17 toolchain
- [ ] Implement core commands, input validation, and clear terminal output
- [ ] Add GitHub Actions workflow to build and run tests on every push

## 4. Unit Tests
- [ ] Write JUnit 5 tests for core domain logic (happy paths and invalid inputs)
- [ ] Test storage read/write round-trips using temporary directories (`@TempDir`)

## 5. Setup Instructions
_Fill in once code is added:_
- Prerequisites (Java 17+, Maven/Gradle)
- Build & test commands (`mvn test` or `./gradlew test`)
- Example CLI usage commands

## 6. Demo and Lessons Learned
- [ ] Record Q1 walkthrough video (architecture + live CLI demo)
- [ ] Write 3–5 bullet points on design mistakes and what you would change next time
