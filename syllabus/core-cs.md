# Track B: Core CS Subjects

Core CS subjects run alongside DSA throughout the year (Wednesday lectures/notes and Friday practice/labs).

## B1. Discrete Mathematics and Logic (Months 1–2)
Folder: [core-cs/discrete-math](../core-cs/discrete-math/)
* Propositional and predicate logic, proofs, induction
* Sets, relations, functions
* Counting, permutations, combinations, probability basics
* Graph theory basics and recurrence relations
* Source: MIT 6.042 or a standard discrete maths textbook
* Deliverable: a short video on induction and recurrences applied to a recursive algorithm

## B2. Digital Logic and Computer Architecture (Months 2–4)
Folder: [core-cs/computer-architecture](../core-cs/computer-architecture/)
* Number systems, binary arithmetic, two's complement, floating point
* Logic gates, combinational and sequential circuits, flip-flops
* Instruction set architecture (RISC-V or MIPS), assembly basics
* CPU datapath and control, pipelining and hazards
* Memory hierarchy: registers, cache (direct mapped, set associative), main memory, virtual memory
* I/O systems, interrupts, DMA
* Parallelism basics: multicore, threads, cache coherence at a high level
* Source: *Computer Organization and Design* (Patterson and Hennessy), nand2tetris, Ben Eater's videos
* Deliverable: build a tiny CPU or ALU in a logic simulator, and a video on how caches speed up array traversal

## B3. Operating Systems (Months 3–6)
Folder: [core-cs/operating-systems](../core-cs/operating-systems/)
* Processes and threads, context switching, system calls
* CPU scheduling (FCFS, SJF, round robin, priority, multilevel feedback queue)
* Synchronization: race conditions, mutexes, semaphores, monitors, classic problems (producer-consumer, readers-writers, dining philosophers)
* Deadlocks: conditions, prevention, avoidance (banker's algorithm), detection
* Memory management: paging, segmentation, TLB, page replacement (FIFO, LRU, optimal), thrashing
* File systems: inodes, directories, allocation methods, journaling
* I/O and disk scheduling
* Virtualization and containers (high level)
* Source: *Operating Systems: Three Easy Pieces* (OSTEP), Silberschatz
* Deliverable: a thread pool and a producer-consumer queue in Java, plus a small process scheduler simulator

## B4. Database Management Systems (Months 5–8)
Folder: [core-cs/dbms](../core-cs/dbms/)
* ER modeling, relational model, keys, constraints
* SQL in depth: joins, subqueries, window functions, CTEs, indexes, views
* Normalization (1NF to BCNF), functional dependencies
* Transactions: ACID, isolation levels, anomalies
* Concurrency control: locking, two-phase locking, MVCC, deadlocks in databases
* Indexing: B+ trees, hash indexes, how the query planner uses them
* Query processing and optimization basics, reading `EXPLAIN`
* Recovery: logs, write-ahead logging, checkpoints
* NoSQL and distributed basics: key-value, document, replication, sharding, CAP theorem
* Source: CMU 15-445, *Database System Concepts* (Silberschatz), PostgreSQL
* Deliverable: design and populate a realistic schema, optimize slow queries with indexes, build a simple key-value store in Java

## B5. Computer Networks (Months 7–9)
Folder: [core-cs/computer-networks](../core-cs/computer-networks/)
* OSI and TCP/IP models
* Application layer: HTTP/1.1, HTTP/2, HTTPS and TLS, DNS, email
* Transport layer: TCP (handshake, congestion and flow control), UDP
* Network layer: IP addressing, subnetting, routing algorithms, NAT
* Link layer: Ethernet, switching, ARP
* Sockets programming in Java
* Security basics: symmetric and asymmetric encryption, certificates
* Source: Kurose and Ross, Wireshark labs
* Deliverable: a multi-client chat server using sockets, and a video tracing what happens when you type a URL in the browser

## B6. Object-Oriented Design and Software Engineering (Months 8–10)
Folder: [core-cs/oop-and-design](../core-cs/oop-and-design/)
* OOP principles in Java: encapsulation, inheritance, polymorphism, abstraction
* SOLID principles, common design patterns (factory, builder, singleton, observer, strategy, decorator)
* Low-level design practice (parking lot, elevator, LRU cache, rate limiter)
* Testing: JUnit, unit vs integration tests, mocking
* Code review, clean code, refactoring
* Java depth: concurrency (`ExecutorService`, `CompletableFuture`, locks), JVM memory model and garbage collection basics
* Source: *Head First Design Patterns*, *Effective Java*, *Clean Code*

## B7. Theory of Computation and Compilers (light, Months 10–11)
* Finite automata, regular expressions, context-free grammars, Turing machines, decidability and NP-completeness at an overview level
* Compiler phases: lexing, parsing, semantic analysis, code generation
* Deliverable: a tiny expression parser or calculator in Java

## B8. System Design Foundations (Months 10–12)
Folder: [core-cs/system-design](../core-cs/system-design/)
* Scalability, latency vs throughput, load balancing, caching, CDNs
* Database choices, sharding, replication, consistency models
* Message queues, event-driven design, rate limiting
* API design, REST, idempotency, authentication basics
* Classic case studies (URL shortener, chat system, news feed, notification service)
* Source: *Designing Data-Intensive Applications*, system design primers on GitHub
