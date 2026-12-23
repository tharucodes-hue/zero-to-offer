# Q3 Project: Core CS Systems Build

**Goal:** Build a foundational systems project in Java from core CS principles—such as an append-log key-value store, a multi-threaded HTTP/1.1 server, or a custom thread-pool library—with unit tests and concurrency benchmarks.

## Tech Stack
- Java 17+ (`java.net`, `java.nio`, `java.util.concurrent`)
- Maven or Gradle
- JUnit 5

## 1. Requirements and Scope
- [ ] Pick one systems build (append-log KV store, mini HTTP server, or thread-pool library)
- [ ] Define supported operations, wire/file protocol, and failure/crash semantics
- [ ] List explicit non-goals (e.g., single-node only, subset of HTTP/1.1)

## 2. Architecture / Design Notes
- [ ] Document threading model, lock granularity, and synchronization invariants
- [ ] Document storage/protocol format (e.g., log record layout, compaction strategy, or request lifecycle)

## 3. Implementation
- [ ] Implement core engine with proper resource management (`AutoCloseable`), thread safety, and graceful shutdown
- [ ] Add basic metrics or timing harness to measure throughput/latency

## 4. Unit Tests
- [ ] Write JUnit 5 tests for single-threaded correctness and error/recovery paths
- [ ] Write multi-threaded stress tests (`ExecutorService` + `CountDownLatch`) to catch race conditions and deadlocks

## 5. Setup Instructions
_Fill in once code is added:_
- Prerequisites (Java 17+, Maven/Gradle)
- Commands to run unit tests, stress tests, and local server/benchmark

## 6. Demo and Lessons Learned
- [ ] Record Q3 walkthrough video (core CS concepts in action + benchmark demo)
- [ ] Document concurrency bugs encountered and how you diagnosed and fixed them
