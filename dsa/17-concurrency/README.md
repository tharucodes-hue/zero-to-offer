# 17. Concurrency

**Priority:** P2

## What the Pattern Is

Concurrency problems coordinate multiple threads sharing state without race conditions, missed wakeups, or deadlocks. In Java, key primitives include `Semaphore`, `CountDownLatch`, `CyclicBarrier`, `ReentrantLock` + `Condition`, and `synchronized` (`wait`/`notifyAll`).

## When to Use It

- Enforcing execution order across threads (`CountDownLatch` or `Semaphore`).
- Alternating or round-robin output (`Semaphore` permits or `synchronized` state flag).
- Barrier synchronization (`CyclicBarrier` / `Semaphore` for `Building H2O`) or thread-safe queues (`Lock` + `notFull`/`notEmpty` conditions).

## Standard Template in Java

```java
// Coordinating threads with Semaphore
private final Semaphore semA = new Semaphore(1);
private final Semaphore semB = new Semaphore(0);

void stepA() throws InterruptedException {
    semA.acquire();
    // work
    semB.release();
}
```

## Common Mistakes

- Using `if` instead of `while` around `wait()` / `await()` (spurious wakeups break invariants).
- Calling `notify()` instead of `notifyAll()`, risking a missed wakeup when multiple threads wait on different conditions.
- Acquiring two locks in inconsistent order, risking deadlock.

## 3 Interview Tips

1. Explain why `while (!condition) wait();` is mandatory for guarding condition waits.
2. Distinguish `Semaphore` (permit counter, releasable by any thread) from `ReentrantLock` (thread-owned mutual exclusion).
3. Mention `ExecutorService` and `BlockingQueue` (`ArrayBlockingQueue`) when discussing production thread-safe designs.
