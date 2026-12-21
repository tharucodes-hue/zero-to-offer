# 02. Two Pointers

**Priority:** P1

## What the Pattern Is

Two pointers uses two indices moving through an array or string—either inward from both ends or in the same direction (slow/fast)—to examine pairs or partition elements in O(n) time and O(1) extra space.

## When to Use It

- Input is sorted (or can be sorted) and you need pairs/triplets matching a target sum.
- You need to compare characters from both ends (palindromes) or compute bounded water/area.
- You need in-place filtering or deduplication with a read pointer and a write pointer.

## Standard Template in Java

```java
int left = 0, right = nums.length - 1;
while (left < right) {
    int sum = nums[left] + nums[right];
    if (sum == target) {
        return new int[] { left, right };
    } else if (sum < target) {
        left++;
    } else {
        right--;
    }
}
```

## Common Mistakes

- Missing duplicate-skipping logic in 3Sum/4Sum, causing duplicate triplets in the output.
- Using `left <= right` when elements cannot be paired with themselves.
- Moving the wrong pointer in greedy boundary problems (always advance the side with the smaller height/bottleneck).

## 3 Interview Tips

1. Ask whether the input is already sorted and whether O(1) extra space is required.
2. When sorting first, explicitly mention the O(n log n) sort cost and check if original indices are needed.
3. Trace `left` and `right` on a 2-element and 3-element example with duplicates before finishing.
