# Database Management Systems (DBMS)

**Timeline:** Months 5–8  
**Primary Sources:** CMU 15-445, *Database System Concepts* (Silberschatz), PostgreSQL documentation

## Core Topics
- ER modeling, relational model, keys, constraints
- SQL in depth: joins, subqueries, window functions, CTEs, indexes, views
- Normalization (1NF through BCNF) and functional dependencies
- Transactions: ACID properties, isolation levels, read phenomena/anomalies
- Concurrency control: locking, two-phase locking (2PL), MVCC, database deadlocks
- Indexing: B+ trees, hash indexes, how the query planner chooses indexes
- Query processing & optimization basics, reading `EXPLAIN` / `EXPLAIN ANALYZE`
- Recovery: write-ahead logging (WAL), checkpoints
- NoSQL and distributed basics: key-value, document, replication, sharding, CAP theorem

## Deliverables
- Design and populate a realistic PostgreSQL schema and optimize slow queries with indexes (`EXPLAIN`).
- Build a simple key-value store in Java.

## Notes
_Add your DBMS notes here as you study._
