# Track A: DSA Syllabus (Java)

Follows the topic order of the Kunal Kushwaha bootcamp. Topics marked `[+]` are additions for the target companies. The tag after each main topic is its interview priority: **P1** is asked constantly, **P2** often, **P3** occasionally.

## Topic Order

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
    * `List` (`ArrayList`), `Map` (`HashMap`, `LinkedHashMap`, `TreeMap`), `Set` (`HashSet`), `Deque` (`ArrayDeque`), `PriorityQueue`
    * Idioms: `getOrDefault`, `computeIfAbsent`, custom `Comparator`
* Arrays (P1) — [dsa/01-arrays-and-hashing](../dsa/01-arrays-and-hashing/) | [dsa/02-two-pointers](../dsa/02-two-pointers/) | [dsa/03-sliding-window-and-prefix-sums](../dsa/03-sliding-window-and-prefix-sums/) | [dsa/04-binary-search](../dsa/04-binary-search/)
    * Introduction, memory management, input and output, `ArrayList` introduction
    * `[+]` 2D arrays and matrix problems
    * `[+]` In-place operations: rotate array, move zeroes, remove duplicates
    * `[+]` Dutch national flag (sort colors)
    * `[+]` Product of array except self
    * Searching: linear search, binary search, modified binary search (first and last position, rotated array, peak element), binary search on 2D arrays, `[+]` binary search on the answer (Koko eating bananas, split array largest sum)
    * Sorting: insertion, selection, bubble, cyclic, count, radix, `[+]` heap sort, `[+]` custom comparators in Java, `[+]` quickselect (kth largest element)
* Pattern questions (P3)
* Strings (P1) — [dsa/05-strings](../dsa/05-strings/)
    * Introduction, how strings work, comparison of methods, operations in strings, `StringBuilder`, `StringBuffer`
    * `[+]` Palindromes, anagrams, group anagrams
    * `[+]` Longest substring without repeating characters, longest palindromic substring
    * `[+]` String compression and parsing problems
* Maths for DSA (P2) — [dsa/15-bit-manipulation-and-math](../dsa/15-bit-manipulation-and-math/)
    * Complete bitwise operators, range of numbers, prime numbers, Sieve of Eratosthenes, Newton's square root method, factors, modulo properties, number theory, HCF and LCM, Euclidean algorithm, `BigInteger` and `BigDecimal`
    * `[+]` Fast exponentiation
    * `[+]` Bit tricks: single number, count set bits, power of two, bitmask subsets
* Recursion (P1) — [dsa/08-recursion-and-backtracking](../dsa/08-recursion-and-backtracking/)
    * Flow of recursive programs and stacks, tree building of function calls, tail recursion
    * Sorting: merge sort, quick sort
    * Backtracking: N-Queens, N-Knights, Sudoku solver, maze problems, `[+]` permutations, combinations, combination sum, `[+]` word search, generate parentheses, palindrome partitioning
    * Recursion on strings, arrays, patterns, subsets, Google/Amazon questions
* Space and Time Complexity Analysis (P1)
    * Best/average/worst cases, linear and divide-and-conquer recurrences, Big-O/Omega/Theta, little notations, space complexity, NP-completeness intro, `[+]` amortized analysis
* Object Oriented Programming (P2) — [core-cs/oop-and-design](../core-cs/oop-and-design/)
    * Classes, instances, `this`, inheritance, abstraction, polymorphism, encapsulation, overloading/overriding, `static`, packages, access control, interfaces, abstract classes, annotations, singleton, `final`/`finalize`/`finally`, cloning, `Object` class, generics, exception handling, collections framework, `Vector`, lambdas, enums
* Linked List (P1) — [dsa/06-linked-lists](../dsa/06-linked-lists/)
    * Singly, doubly, circular linked lists, fast and slow pointer, cycle detection, reversal, recursion
    * `[+]` Merge two sorted lists, merge K sorted lists, remove Nth from end, copy list with random pointer
* Stacks and Queues (P1) — [dsa/07-stacks-and-queues](../dsa/07-stacks-and-queues/)
    * Push/pop efficient, queue using stack and vice versa, circular queue, interview problems
    * `[+]` Monotonic stack (next greater element, daily temperatures, largest rectangle in histogram)
    * `[+]` Monotonic deque (sliding window maximum), Min stack, `ArrayDeque` instead of `Stack`
* File handling (P3)
* Trees (P1) — [dsa/09-trees](../dsa/09-trees/)
    * Binary trees, binary search trees, DFS, BFS
    * `[+]` Height, diameter, balanced tree, symmetric tree, LCA, path sum, max path sum, level order, zigzag, left/right views, validate BST, kth smallest in BST, construct from traversals, serialize/deserialize
    * AVL trees, Segment tree, Fenwick tree / Binary Indexed Tree
* Heaps (P1) — [dsa/10-heaps](../dsa/10-heaps/)
    * Theory, `PriorityQueue`, heapsort, two heaps method, k-way merge, top k elements, interval problems
    * `[+]` Task scheduler, meeting rooms II, reorganize string
* HashMap (P1) — [dsa/01-arrays-and-hashing](../dsa/01-arrays-and-hashing/) | [dsa/16-design](../dsa/16-design/)
    * Hash theory, chaining, probing, map using LinkedList/hash, Huffman coding, Karp-Rabin string matching
    * `[+]` Frequency maps, two sum, top K frequent elements, subarray sum equals K, longest consecutive sequence, LRU cache
* Subarray Questions (P1) — [dsa/02-two-pointers](../dsa/02-two-pointers/) | [dsa/03-sliding-window-and-prefix-sums](../dsa/03-sliding-window-and-prefix-sums/)
    * Sliding window, two pointer, Kadane's algorithm
    * `[+]` Three sum, container with most water, trapping rain water
    * `[+]` Fixed and variable window, minimum window substring, longest repeating character replacement
    * `[+]` Prefix sums, difference arrays, 2D prefix sums
* Tries (P2) — [dsa/11-tries](../dsa/11-tries/)
    * `[+]` Insert, search, prefix search, word search II, autocomplete, longest common prefix
* Graphs (P1) — [dsa/12-graphs](../dsa/12-graphs/)
    * BFS, DFS, connected components, MST (Kruskal, Prim), Dijkstra, topological sort, Bellman-Ford, A*
    * `[+]` Grid graphs (number of islands, rotting oranges, flood fill), cycle detection (directed/undirected), Union-Find (DSU), Floyd-Warshall, bipartite check, clone graph, word ladder, SCCs and bridges
* Dynamic Programming (P1) — [dsa/13-dynamic-programming](../dsa/13-dynamic-programming/)
    * Recursion -> memoization -> tabulation -> space optimization, complexity analysis
    * 0/1 knapsack, subsets, unbounded knapsack, subsequences, string DP
    * `[+]` 1D DP (climbing stairs, house robber, coin change, decode ways), Grid DP (unique paths, min path sum), LIS, stock variants, interval DP, DP on trees, bitmask DP
* Greedy Algorithms (P2) — [dsa/14-greedy](../dsa/14-greedy/)
    * `[+]` When greedy works vs fails, interval scheduling, jump game, gas station, assign cookies
* `[+]` Java Collections and Concurrency (P2) — [dsa/17-concurrency](../dsa/17-concurrency/)
    * `ArrayList`, `HashMap`, `TreeMap`, `LinkedHashMap`, `ArrayDeque`, `PriorityQueue`
    * Threads, synchronization, `ExecutorService`
* `[+]` SQL (P2) — [dsa/18-sql](../dsa/18-sql/)
    * Joins, window functions, ranking, CTEs, aggregation
* `[+]` Interview Mode (all year, heavier in Q4)
    * Timed sets: 45 minutes for a medium, 25 minutes each for two mediums
    * Explaining out loud: clarify, brute force, optimize, code, test, state complexity
    * Weekly mock interviews, mistakes log, and [company-wise](../dsa/company-wise/) sets

## Advanced Concepts Apart from Interviews (P3, do these last)

* Bitwise plus DP, Extended Euclidean algorithm, Modulo multiplicative inverse, Linear Diophantine equations
* Matrix exponentiation, Mathematical expectation, Catalan numbers
* Fermat's theorem, Wilson's theorem, Euler's theorem, Lucas theorem, Chinese remainder theorem, Euler totient
* NP-completeness, Multithreading, Square root decomposition

## Practice Targets per Topic

| Priority | Problems per topic | Notes |
|---|---|---|
| P1 | 15 to 25 | Mix of easy, medium and a few hard. Re-solve the ones you missed after a week. |
| P2 | 8 to 12 | Mostly medium. |
| P3 | 3 to 5 | Learn the idea and solve the classic problems. |

Target: about 300 to 400 problems across the year.
