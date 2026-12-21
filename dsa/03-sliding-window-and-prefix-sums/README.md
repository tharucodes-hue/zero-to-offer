# 03. Sliding Window and Prefix Sums

**Priority:** P1

## What the Pattern Is

Sliding window maintains a contiguous `[left, right]` range and updates window state incrementally as pointers advance, avoiding repeated recomputation. Prefix sums precompute cumulative totals (or modulo/XOR states) so any subarray aggregate is answered in O(1) time.

## When to Use It

- **Fixed/Variable Sliding Window:** Contiguous subarray or substring problems with non-negative elements or monotonic validity (longest/shortest window meeting a constraint).
- **Prefix Sums + HashMap:** Subarray sum/balance equals `k` when negative numbers are present (sliding window cannot shrink reliably with negatives).

## Standard Template in Java

```java
// Variable sliding window
int left = 0, best = 0;
for (int right = 0; right < s.length(); right++) {
    // add s.charAt(right) to window state
    while (/* window violates constraint */ false) {
        // remove s.charAt(left) from window state
        left++;
    }
    best = Math.max(best, right - left + 1);
}
```

## Common Mistakes

- Using sliding window on arrays with negative numbers for target sum problems (use prefix sum + `HashMap` instead).
- Forgetting to initialize prefix-sum `Map` with `map.put(0, 1)` (or `(0, -1)` for length).
- Shrinking with `if` instead of `while` when minimizing window length, or vice versa.

## 3 Interview Tips

1. First check whether numbers can be negative: non-negative favors sliding window, arbitrary integers favor prefix sums + `HashMap`.
2. Clearly state the window invariant (what condition makes `[left, right]` valid).
3. Watch for `while (valid)` vs `while (!valid)` depending on whether you maximize or minimize the window size.
