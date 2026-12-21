# 04. Binary Search

**Priority:** P1

## What the Pattern Is

Binary search halves a monotonic search space at each step, achieving O(log n) lookup. Beyond sorted arrays, it applies to rotated arrays, 2D matrices, and "binary search on the answer" where a feasibility predicate flips from false to true (or true to false) at a threshold.

## When to Use It

- Sorted array or sorted 2D matrix lookup in O(log n).
- Finding first/last occurrence (lower/upper bound) or peak/pivot in rotated/bitonic arrays.
- Minimizing a maximum (or maximizing a minimum) where you can write an O(n) `canDo(mid)` helper.

## Standard Template in Java

```java
int lo = 0, hi = nums.length - 1;
while (lo <= hi) {
    int mid = lo + (hi - lo) / 2;
    if (nums[mid] == target) {
        return mid;
    } else if (nums[mid] < target) {
        lo = mid + 1;
    } else {
        hi = mid - 1;
    }
}
return -1;
```

## Common Mistakes

- Integer overflow from `(lo + hi) / 2` instead of `lo + (hi - lo) / 2`.
- Infinite loops when using `lo < hi` with `lo = mid` (must round `mid` up or avoid `lo = mid`).
- Choosing the wrong initial `[lo, hi]` bounds for binary search on the answer.

## 3 Interview Tips

1. State the monotonic predicate explicitly—especially for binary search on the answer.
2. Always trace a 1-element and 2-element array (`[1, 2]`) to prove your loop terminates.
3. For rotated arrays, remember at least one half (`[lo, mid]` or `[mid, hi]`) is always sorted.
