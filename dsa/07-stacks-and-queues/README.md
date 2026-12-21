# 07. Stacks and Queues

**Priority:** P1

## What the Pattern Is

Stacks (LIFO) track nested structure or the most recent unresolved element, while queues/deques (FIFO / double-ended) track arrival order or sliding extrema. A monotonic stack maintains elements in strictly increasing or decreasing order to find next/previous greater or smaller elements in O(n) total time.

## When to Use It

- Matching brackets, evaluating expressions (RPN, calculators), or undoing recent state.
- Next greater/smaller element, daily temperatures, stock span, or histogram rectangles (monotonic stack).
- Queue behavior, BFS, or sliding window max/min (monotonic `ArrayDeque`).

## Standard Template in Java

```java
// Monotonic decreasing stack for Next Greater Element
Deque<Integer> stack = new ArrayDeque<>(); // stores indices
int[] ans = new int[nums.length];
Arrays.fill(ans, -1);
for (int i = 0; i < nums.length; i++) {
    while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
        ans[stack.pop()] = nums[i];
    }
    stack.push(i);
}
```

## Common Mistakes

- Using legacy `java.util.Stack` (synchronized and slow) instead of `ArrayDeque<Integer>`.
- Storing values instead of indices on a monotonic stack when distances or widths are needed.
- Forgetting to flush remaining elements on the stack after the loop (e.g., histogram sentinel).

## 3 Interview Tips

1. Use `Deque<T> stack = new ArrayDeque<>()` in Java and mention why it's preferred over `Stack`.
2. For monotonic stacks, prove O(n) time by noting each index is pushed once and popped at most once.
3. For circular arrays (`Next Greater Element II`), loop `2 * n` times using `i % n`.
