# 14. Greedy

**Priority:** P2

## What the Pattern Is

Greedy algorithms make the locally optimal choice at each step without revisiting earlier decisions. When the **greedy choice property** holds (often after sorting), greedy runs in O(n log n) or O(n) instead of O(n^2) DP.

## When to Use It

- Interval scheduling, merging, or minimum arrows/rooms (usually sort by end time or start time).
- Reachability or circular tour problems (tracking farthest reach or running net balance).
- Matching/partitioning problems where exchanging two choices never worsens the answer.

## Standard Template in Java

```java
// Interval scheduling: sort by end time, pick non-overlapping intervals
Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
int count = 0, lastEnd = Integer.MIN_VALUE;
for (int[] iv : intervals) {
    if (iv[0] >= lastEnd) {
        count++;
        lastEnd = iv[1];
    }
}
```

## Common Mistakes

- Assuming greedy works without checking a counterexample (e.g., Coin Change fails with greedy on coins `[1, 3, 4]` for `6`).
- Sorting intervals by start time when sorting by end time is required (non-overlapping max intervals).
- Integer overflow in comparator subtraction `a[1] - b[1]`.

## 3 Interview Tips

1. Before committing to greedy, try to construct a small counterexample; if one exists, switch to DP.
2. Briefly explain the exchange argument ("picking the interval that ends earliest leaves the most room for the rest").
3. For two-pass greedy problems like `Candy`, verify both left-to-right and right-to-left constraints separately.
