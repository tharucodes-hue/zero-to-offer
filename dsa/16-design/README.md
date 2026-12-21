# 16. Design

**Priority:** P2

## What the Pattern Is

Data structure design problems combine two or more standard structures (like `HashMap` + doubly linked list, `HashMap` + `ArrayList`, or `HashMap` + `TreeMap`) so every required API operation hits a strict time complexity target such as O(1) or O(log n).

## When to Use It

- You need multiple invariants simultaneously: e.g., O(1) lookup by key AND O(1) eviction by recency/frequency, or O(1) random sampling + deletion.
- Implementing caches (`LRU`, `LFU`), history stacks, rate limiters, or versioned key-value stores.

## Standard Template in Java

```java
// Swap-with-last trick for O(1) removal from an ArrayList
int idx = indexMap.get(val);
int last = list.get(list.size() - 1);
list.set(idx, last);
indexMap.put(last, idx);
list.remove(list.size() - 1);
indexMap.remove(val);
```

## Common Mistakes

- Updating `indexMap` in the wrong order during swap-with-last when `val` is already the last element.
- Forgetting sentinel `head`/`tail` dummy nodes in a doubly linked list, leading to messy null checks.
- Ignoring capacity edge cases (`capacity == 0` in LFU Cache, or updating an existing key in LRU Cache).

## 3 Interview Tips

1. List every required method and its target Big-O before choosing the underlying data structures.
2. In Java, mention sentinel nodes for custom doubly linked lists so interviews don't stall on null-pointer checks.
3. Explicitly clarify tie-breaking rules (e.g., LFU evicts the least-recently-used among keys with minimum frequency).
