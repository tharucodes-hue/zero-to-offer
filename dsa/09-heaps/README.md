# 09. Heaps

**Priority:** P1

## What the Pattern Is

A heap (`PriorityQueue` in Java) maintains the minimum or maximum element at the root with O(log n) insertion/removal and O(1) peek. It solves Top-K, K-way merge, interval scheduling, and two-heap streaming median problems without repeatedly re-sorting.

## When to Use It

- Finding Top-K largest/smallest/closest elements (keep a heap of size `k`).
- Merging `k` sorted lists/arrays or processing events ordered by time/priority.
- Maintaining a running median with a max-heap (lower half) and a min-heap (upper half).

## Standard Template in Java

```java
// Min-heap of size k to keep the k largest elements in O(n log k)
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
for (int num : nums) {
    minHeap.offer(num);
    if (minHeap.size() > k) {
        minHeap.poll();
    }
}
```

## Common Mistakes

- Using `b - a` in a Java comparator, which overflows on extreme integers (`Integer.MIN_VALUE`); use `Integer.compare(b, a)` or `Comparator.reverseOrder()`.
- Building a max-heap when a size-`k` min-heap is needed for Top-K largest (O(n log k) beats O(n log n)).
- Mutating elements already inside a `PriorityQueue`—the heap will not re-heapify automatically.

## 3 Interview Tips

1. Explain why a size-`k` **min-heap** finds the `k` **largest** elements (and vice versa).
2. Mention Quickselect O(n) average time as an alternative when `k` is static and order doesn't matter.
3. Always use `Integer.compare` or `Comparator.comparingInt` to avoid subtraction overflow.
