# Zero to Offer: 1-Year Bootcamp Syllabus

Jan 2027 to Dec 2027 | Language: Java | Channel: Tharu Codes (series: Zero to Offer)

Track-specific breakdowns:
- [Track A: DSA Syllabus](dsa.md)
- [Track B: Core CS Subjects](core-cs.md)
- [Track C: Open Source, GSoC, and MLH](open-source.md)
- [Track D: Tools and Quarterly Projects](projects.md)

## How this syllabus works

Four tracks run in parallel, not one after another.

- Track A: DSA in Java (the daily backbone)
- Track B: Core CS (Discrete Math, Computer Architecture, OS, DBMS, Networks, and more)
- Track C: Open source, GSoC and MLH (public proof of work)
- Track D: Projects and engineering tools (Git, Linux, SQL, Docker, a big project)

Weekly rhythm (adjust to available hours; 3 scheduled video uploads on Mon, Wed, Sat):

| Day | Focus |
|---|---|
| Mon | DSA topic study + **Upload Video 1** (Pattern / Concept + 1–2 walkthroughs; ~30 min record, ~30–45 min edit) |
| Tue | DSA problems + re-solve 1-week-old problems |
| Wed | Core CS subject (lecture and notes) + **Upload Video 2** (Core CS concept or lab demo; ~30 min record, ~30–45 min edit) |
| Thu | DSA problems plus open-source issue reading / small PR work |
| Fri | Core CS practice (questions, small labs) + quarterly project work |
| Sat | Revision + project/open-source progress + **Upload Video 3** (Problem breakdown / mistakes & OS corner; ~30 min record, ~30–45 min edit) |
| Sun | Rest, plan next week, run `python scripts/update_progress.py`, push weekly updates, post LinkedIn summary |

Rule for every topic: learn it, solve problems on it, write short notes, then teach it in your Mon/Wed/Sat uploads. If you cannot explain it on camera, you have not learned it yet.

## Quarter overview

| Quarter | Months | DSA | Core CS | Open source / GSoC / MLH | Projects |
|---|---|---|---|---|---|
| Q1 | Jan-Mar | Foundations, patterns | Discrete Math, Computer Architecture, Intro to OS | Git, first contributions, pick GSoC orgs, draft proposal | Linux and Git fluency, CLI project |
| Q2 | Apr-Jun | Trees, graphs, backtracking, DP | OS (deep), DBMS | GSoC proposal submitted, coding period begins; MLH programs | Database-backed app |
| Q3 | Jul-Sep | Hard problems, timed contests | Networks, DBMS advanced, OOP and design patterns | GSoC coding continues, final evaluation | Backend project with tests |
| Q4 | Oct-Dec | Mocks, company-style sets | Revision of all core CS, system design intro, TOC and compilers (light) | Continue contributing, write up GSoC | Capstone project, resume, applications |

GSoC and MLH dates change every year. Check summerofcode.withgoogle.com and mlh.io in early January 2027 for exact timelines and eligibility.

## Track A: DSA Syllabus

Follows the topic order of the Kunal Kushwaha bootcamp. Topics marked `[+]` are additions for the target companies. The tag after each main topic is its interview priority: P1 is asked constantly, P2 often, P3 occasionally.

* Git and GitHub (P3)
* Introduction to Programming (P3)
    * Types of languages
    * Memory management
* Flow of the program (P3)
    * Flowcharts
    * Pseudocode
* Introduction to Java (P3)
    * How it works
    * Setup and installation
    * Input and output in Java
    * Conditionals and loops: if-else, loops, switch statements
    * Data types
    * Coding best practices
* Functions (P3)
    * Introduction
    * Scoping in Java
    * Shadowing
    * Variable length arguments
    * Overloading
* `[+]` Java Collections Basics (P1 prerequisite, before HashMap-heavy problems)
    * `List` (`ArrayList`), `Map` (`HashMap`, `LinkedHashMap`, `TreeMap`), `Set` (`HashSet`)
    * `Deque` (`ArrayDeque`), `PriorityQueue`
    * Common idioms: `getOrDefault`, `computeIfAbsent`, custom `Comparator`
* Arrays (P1)
    * Introduction
    * Memory management
    * Input and output
    * ArrayList introduction
    * `[+]` 2D arrays and matrix problems
    * `[+]` In-place operations: rotate array, move zeroes, remove duplicates
    * `[+]` Dutch national flag (sort colors)
    * `[+]` Product of array except self
    * Searching
        * Linear search
        * Binary search
        * Modified binary search (first and last position, rotated array, peak element)
        * Binary search on 2D arrays
        * `[+]` Binary search on the answer (Koko eating bananas, split array largest sum)
    * Sorting
        * Insertion sort
        * Selection sort
        * Bubble sort
        * Cyclic sort
        * Count sort
        * Radix sort
        * `[+]` Heap sort
        * `[+]` Custom comparators in Java
        * `[+]` Quickselect (kth largest element)
* Pattern questions (P3)
* Strings (P1)
    * Introduction
    * How strings work
    * Comparison of methods
    * Operations in strings
    * StringBuilder in Java
    * StringBuffer
    * `[+]` Palindromes, anagrams, group anagrams
    * `[+]` Longest substring without repeating characters, longest palindromic substring
    * `[+]` String compression and parsing problems
* Maths for DSA (P2)
    * Introduction
    * Complete bitwise operators
    * Range of numbers
    * Prime numbers
    * Sieve of Eratosthenes
    * Newton's square root method
    * Factors
    * Modulo properties
    * Number theory
    * HCF and LCM
    * Euclidean algorithm
    * BigInteger and BigDecimal
    * `[+]` Fast exponentiation
    * `[+]` Bit tricks: single number, count set bits, power of two, bitmask subsets
* Recursion (P1)
    * Introduction
    * Flow of recursive programs and stacks
    * Why recursion
    * Tree building of function calls
    * Tail recursion
    * Sorting
        * Merge sort
        * Quick sort
    * Backtracking
        * N-Queens
        * N-Knights
        * Sudoku solver
        * Maze problems
        * `[+]` Permutations, combinations, combination sum
        * `[+]` Word search, generate parentheses, palindrome partitioning
    * Recursion string problems
    * Recursion Google and Amazon questions
    * Recursion array problems
    * Recursion pattern problems
    * Subset questions
* Space and Time Complexity Analysis (P1)
    * Introduction
    * Comparisons of various cases
    * Solving linear recurrence relations
    * Solving divide and conquer recurrence relations
    * Big-O, Big-Omega, Big-Theta notations
    * Little notations
    * Space complexity
    * Complexity discussion of all the problems we do
    * NP-completeness introduction
    * `[+]` Amortized analysis
* Object Oriented Programming (P2)
    * Introduction
    * Classes and their instances
    * this keyword in Java
    * Properties: inheritance, abstraction, polymorphism, encapsulation
    * Overloading and overriding
    * Static and non-static
    * Packages
    * Access control
    * Interfaces
    * Abstract classes
    * Annotations
    * Singleton class
    * final, finalize, finally
    * Object cloning
    * Object class
    * Generics
    * Exception handling
    * Collections framework
    * Vector class
    * Lambda expressions
    * Enums
* Linked List (P1)
    * Introduction
    * Singly, doubly and circular linked lists
    * Fast and slow pointer
    * Cycle detection
    * Reversal of linked list
    * Linked list with recursion
    * `[+]` Merge two sorted lists, merge K sorted lists, remove Nth from end
    * `[+]` Copy list with random pointer
* Stacks and Queues (P1)
    * Introduction
    * Push efficient
    * Pop efficient
    * Queue using stack and vice versa
    * Circular queue
    * Interview problems
    * `[+]` Monotonic stack: next greater element, daily temperatures, largest rectangle in histogram
    * `[+]` Monotonic deque: sliding window maximum
    * `[+]` Min stack, ArrayDeque instead of Stack
* File handling (P3)
* Trees (P1)
    * Introduction
        * Binary trees
        * Binary search trees
    * Interview questions
        * DFS
        * BFS
        * `[+]` Height, diameter, balanced tree, symmetric tree
        * `[+]` Lowest common ancestor, path sum, maximum path sum
        * `[+]` Level order, zigzag, left and right views
        * `[+]` Validate BST, kth smallest in BST
        * `[+]` Construct tree from traversals, serialize and deserialize
    * AVL trees
    * Segment tree
    * Fenwick tree / Binary Indexed Tree
* Heaps (P1)
    * Introduction
        * Theory
        * Priority queue
        * Heapsort
    * Two heaps method
    * k-way merge
    * Top k elements
    * Interval problems
    * `[+]` Task scheduler, meeting rooms II, reorganize string
* HashMap (P1)
    * Introduction
        * Theory: how it works
        * Comparisons of various forms
        * Limitations and how to solve
        * Map using LinkedList
        * Map using hash
        * Chaining
        * Probing
    * Huffman coding
    * Karp-Rabin string matching algorithm
    * `[+]` Frequency maps, two sum, top K frequent elements
    * `[+]` Subarray sum equals K (prefix sum with a map)
    * `[+]` Longest consecutive sequence
    * `[+]` LRU cache
* Subarray Questions (P1)
    * Sliding window
    * Two pointer
    * Kadane's algorithm
    * `[+]` Two pointers in depth: three sum, container with most water, trapping rain water
    * `[+]` Sliding window in depth: fixed and variable window, minimum window substring, longest repeating character replacement
    * `[+]` Prefix sums, difference arrays, 2D prefix sums
* Tries (P2)
    * `[+]` Insert, search, prefix search
    * `[+]` Word search II, autocomplete, longest common prefix
* Graphs (P1)
    * Introduction
    * BFS
    * DFS
    * Working with graph components
    * Minimum spanning trees
    * Kruskal algorithm
    * Prim's algorithm
    * Dijkstra's shortest path algorithm
    * Topological sort
    * Bellman-Ford
    * A* pathfinding algorithm
    * `[+]` Grid graphs: number of islands, rotting oranges, flood fill
    * `[+]` Cycle detection in directed and undirected graphs
    * `[+]` Union-find (disjoint set union)
    * `[+]` Floyd-Warshall, bipartite check, clone graph, word ladder
    * `[+]` Strongly connected components and bridges
* Dynamic Programming (P1)
    * Introduction
    * Recursion, recursion with DP, iteration, iteration with space optimization
    * Complexity analysis
    * 0/1 knapsack
    * Subset questions
    * Unbounded knapsack
    * Subsequence questions
    * String DP
    * `[+]` 1D DP: climbing stairs, house robber, coin change, decode ways
    * `[+]` Grid DP: unique paths, minimum path sum
    * `[+]` Longest increasing subsequence
    * `[+]` Stock buy and sell variants
    * `[+]` Interval DP, DP on trees, bitmask DP
* Greedy Algorithms (P2)
    * `[+]` When greedy works and when it fails
    * `[+]` Interval scheduling, jump game, gas station, assign cookies
* `[+]` Java Collections and Concurrency (P2)
    * ArrayList, HashMap, TreeMap, LinkedHashMap, ArrayDeque, PriorityQueue
    * Threads, synchronization, ExecutorService (also covered in the OS block)
* `[+]` Interview Mode (all year, heavier in the last quarter)
    * Timed sets: 45 minutes for a medium, 25 minutes each for two mediums
    * Explaining out loud: clarify, brute force, optimize, code, test, state complexity
    * Weekly mock interviews
    * A mistakes log of every failed problem and the pattern you missed
    * Company-tagged problem sets once the topics above are done

Advanced concepts apart from interviews (P3, do these last):

* Bitwise plus DP
* Extended Euclidean algorithm
* Modulo multiplicative inverse
* Linear Diophantine equations
* Matrix exponentiation
* Mathematical expectation
* Catalan numbers
* Fermat's theorem
* Wilson's theorem
* Euler's theorem
* Lucas theorem
* Chinese remainder theorem
* Euler totient
* NP-completeness
* Multithreading
* Square root decomposition

## Track B: Core CS subjects

### B1. Discrete mathematics and logic (Months 1-2)

* Propositional and predicate logic, proofs, induction
* Sets, relations, functions
* Counting, permutations, combinations, probability basics
* Graph theory basics and recurrence relations
* Source: MIT 6.042 or a standard discrete maths textbook
* Deliverable: a short video on induction and recurrences applied to a recursive algorithm

### B2. Digital logic and Computer Architecture (Months 2-4)

* Number systems, binary arithmetic, two's complement, floating point
* Logic gates, combinational and sequential circuits, flip-flops
* Instruction set architecture (RISC-V or MIPS), assembly basics
* CPU datapath and control, pipelining and hazards
* Memory hierarchy: registers, cache (direct mapped, set associative), main memory, virtual memory
* I/O systems, interrupts, DMA
* Parallelism basics: multicore, threads, cache coherence at a high level
* Source: Computer Organization and Design (Patterson and Hennessy), nand2tetris, Ben Eater's videos
* Deliverable: build a tiny CPU or ALU in a logic simulator, and a video on how caches speed up array traversal

### B3. Operating Systems (Months 3-6)

* Processes and threads, context switching, system calls
* CPU scheduling (FCFS, SJF, round robin, priority, multilevel feedback queue)
* Synchronization: race conditions, mutexes, semaphores, monitors, classic problems (producer-consumer, readers-writers, dining philosophers)
* Deadlocks: conditions, prevention, avoidance (banker's algorithm), detection
* Memory management: paging, segmentation, TLB, page replacement (FIFO, LRU, optimal), thrashing
* File systems: inodes, directories, allocation methods, journaling
* I/O and disk scheduling
* Virtualization and containers (high level)
* Source: Operating Systems: Three Easy Pieces (OSTEP), Silberschatz
* Deliverable: a thread pool and a producer-consumer queue in Java, plus a small process scheduler simulator

### B4. Database Management Systems (Months 5-8)

* ER modeling, relational model, keys, constraints
* SQL in depth: joins, subqueries, window functions, CTEs, indexes, views
* Normalization (1NF to BCNF), functional dependencies
* Transactions: ACID, isolation levels, anomalies
* Concurrency control: locking, two-phase locking, MVCC, deadlocks in databases
* Indexing: B+ trees, hash indexes, how the query planner uses them
* Query processing and optimization basics, reading EXPLAIN
* Recovery: logs, write-ahead logging, checkpoints
* NoSQL and distributed basics: key-value, document, replication, sharding, CAP theorem
* Source: CMU 15-445, Database System Concepts (Silberschatz), PostgreSQL
* Deliverable: design and populate a realistic schema, optimize slow queries with indexes, build a simple key-value store in Java

### B5. Computer Networks (Months 7-9)

* OSI and TCP/IP models
* Application layer: HTTP/1.1, HTTP/2, HTTPS and TLS, DNS, email
* Transport layer: TCP (handshake, congestion and flow control), UDP
* Network layer: IP addressing, subnetting, routing algorithms, NAT
* Link layer: Ethernet, switching, ARP
* Sockets programming in Java
* Security basics: symmetric and asymmetric encryption, certificates
* Source: Kurose and Ross, Wireshark labs
* Deliverable: a multi-client chat server using sockets, and a video tracing what happens when you type a URL in the browser

### B6. Object-oriented design and software engineering (Months 8-10)

* OOP principles in Java: encapsulation, inheritance, polymorphism, abstraction
* SOLID principles, common design patterns (factory, builder, singleton, observer, strategy, decorator)
* Low-level design practice (parking lot, elevator, LRU cache, rate limiter)
* Testing: JUnit, unit vs integration tests, mocking
* Code review, clean code, refactoring
* Java depth: concurrency (ExecutorService, CompletableFuture, locks), JVM memory model and garbage collection basics
* Source: Head First Design Patterns, Effective Java, Clean Code

### B7. Theory of computation and compilers (light, Months 10-11)

* Finite automata, regular expressions, context-free grammars, Turing machines, decidability and NP-completeness at an overview level
* Compiler phases: lexing, parsing, semantic analysis, code generation
* Deliverable: a tiny expression parser or calculator in Java

### B8. System design foundations (Months 10-12)

* Scalability, latency vs throughput, load balancing, caching, CDNs
* Database choices, sharding, replication, consistency models
* Message queues, event-driven design, rate limiting
* API design, REST, idempotency, authentication basics
* Classic case studies (URL shortener, chat system, news feed, notification service)
* Source: Designing Data-Intensive Applications, system design primers on GitHub

## Track C: Open source, GSoC and MLH

### C1. Foundations (Jan-Feb)

* Git and GitHub in depth: branching, rebasing, resolving conflicts, pull requests, issues, forks
* Reading other people's code, navigating a large repository, running tests locally
* Writing a good issue, a good pull request, and a good commit message
* Linux command line comfort
* First contributions: documentation fixes, typos, tests, "good first issue" labels

### C2. Choosing organizations (Feb-Mar)

* Browse the GSoC organizations list once announced, and last year's accepted projects
* Pick 2 to 4 organizations that use Java (or a language you can learn), have active mentors, and have beginner-friendly issues
* Join their chat or mailing list, introduce yourself, read their contribution guide
* Start with small fixes, then move to bigger issues over several weeks
* Contributions before the application period matter a lot

### C3. Proposal (Mar-Apr)

* Pick a project idea, discuss it with mentors early, refine it based on feedback
* Write the proposal: problem, plan, week-by-week timeline, deliverables, background, prior contributions
* Get the draft reviewed by mentors and submit before the deadline
* Have a backup plan in case of non-selection

### C4. Coding period and beyond (May-Aug)

* Communicate with the mentor weekly, post progress updates, ask for help early
* Make small, well-tested pull requests rather than one huge one
* Document the work and record a short video or blog post for each milestone

### C5. MLH

* Major League Hacking runs student hackathons and fellowship programs. Check mlh.io for current programs, eligibility and deadlines.
* Join one or two hackathons for practice building under time pressure
* Apply to an MLH Fellowship track when applications open
* If GSoC does not work out: keep contributing, and apply to other programs (MLH Fellowship, LFX Mentorship, Outreachy if eligible, Hacktoberfest as practice)

Measure progress by merged pull requests, projects understood well, and at least one significant contribution you can explain in an interview.

## Track D: Tools and projects

Tools to learn alongside (small blocks, not separate months):

* Linux, shell scripting, grep, sed, awk, ssh
* Git workflows
* SQL and PostgreSQL
* Docker basics
* Build tools: Maven or Gradle
* Basic testing and CI with GitHub Actions

Projects (one per quarter, each documented in videos):

1. Q1: Command-line tool or small game in Java, with tests, published on GitHub (folder: `q1-cli-tool`)
2. Q2: Database-backed web app using Spring Boot and PostgreSQL (folder: `q2-spring-boot-postgres-app`)
3. Q3: Something from core CS learning, such as a key-value store, a mini HTTP server, or a thread-pool library (folder: `q3-core-cs-project`)
4. Q4: Capstone project combining backend, database, tests, Docker and a CI pipeline, with a clear README and a short demo video (folder: `q4-capstone`)

Cloud, Terraform, CI/CD at depth, and AI and LLM work come after this year.

## Month-by-month plan

| Month | DSA | Core CS | Open source / career |
|---|---|---|---|
| Jan | Java & Collections for DSA, arrays, hashing, two pointers, sliding window | Discrete math begins | Git, GitHub, first small contributions, set up channel |
| Feb | Prefix sums, binary search, linked lists, stacks | Computer architecture begins | Choose GSoC organizations, join their communities |
| Mar | Recursion, sorting, bit manipulation, math | Architecture continues, intro to OS | Real issue fixes, start proposal draft |
| Apr | Trees, heaps | OS: processes, scheduling | Submit GSoC proposal, MLH hackathon |
| May | Graphs | OS: synchronization, deadlocks | Coding period (if selected) or continue contributions |
| Jun | Backtracking, DP 1D | OS: memory, file systems | Contributions, project Q2 |
| Jul | DP advanced, greedy | DBMS: SQL, normalization | Contributions, midpoint review |
| Aug | Advanced graphs, segment trees | DBMS: transactions, indexing, recovery | GSoC final work, write-up |
| Sep | Strings, hard problems | Computer networks | Backend project, MLH Fellowship applications |
| Oct | Timed practice, contests | OOP and design patterns, low-level design | Hacktoberfest, open source continues |
| Nov | Company-style sets, mocks | System design foundations, revision | Capstone project, resume |
| Dec | Mocks, revision | Revision of all subjects, TOC and compilers light | Year-end review, plan year 2, start applying |

## Weekly 3-Video Schedule (Mon / Wed / Sat)

Keep recording and editing focused so 3 uploads per week remain sustainable alongside study and projects (aim for ~60–75 minutes total per video: ~25–30 min recording + ~30–45 min editing/uploading):

1. **Monday (DSA Pattern & Walkthrough):** Introduce the week's DSA pattern (5–8 min) + walk through 1–2 problems from brute force to optimal in Java (15–20 min).
2. **Wednesday (Core CS / Engineering):** Teach one Core CS concept, run a quick lab/demo, or share a quarterly project milestone (15–25 min).
3. **Saturday (Deep Dive, Mistakes & Open Source):** Break down a harder problem, cover "what confused me / mistakes made this week" (5 min), and share an open-source progress update (5 min).

## What each target company tends to test

Commonly reported patterns, not guarantees. Process and difficulty vary by role, level and year, so check each company's careers page and recent candidate reports.

| Company | DSA emphasis | Also prepare |
|---|---|---|
| Google | Graphs, DP, trees, strings, hard problems, follow-up questions | Clear communication of approach, system design for experienced roles |
| Meta | Speed on mediums: arrays, strings, trees, graphs, BFS and DFS, usually two problems in one round | Behavioral round, system design for experienced roles |
| Goldman Sachs | Online assessment with arrays, strings, DP, sometimes SQL, then technical rounds | OOP, DBMS, OS, puzzles, projects |
| JPMorgan | Online coding assessment, then DSA and core CS rounds | OOP, DBMS, OS, Java depth, projects, behavioral |
| OpenAI | Strong fundamentals with practical coding, such as implementing real data structures or debugging | Concurrency, strong projects, ML depth for ML roles |
| Anthropic | Strong fundamentals with practical coding | Concurrency, strong projects, ML depth for ML roles, thoughtful engineering discussion |

## Practice targets per topic

| Priority | Problems per topic | Notes |
|---|---|---|
| P1 | 15 to 25 | Mix of easy, medium and a few hard. Re-solve the ones you missed after a week. |
| P2 | 8 to 12 | Mostly medium. |
| P3 | 3 to 5 | Learn the idea and solve the classic problems. |

About 300 to 400 problems across the year.
