# 11. Recursion and Backtracking

**Priority:** P1

## What the Pattern Is

Recursion solves a problem by reducing it to smaller subproblems of the same form. Backtracking systematically explores a decision tree by choosing an option, recursing, and undoing the choice ("choose, explore, unchoose") while pruning invalid branches early.

## When to Use It

- Generating all subsets, permutations, combinations, or partitions.
- Constraint-satisfaction search on grids or boards (Word Search, N-Queens, Sudoku).
- When `n` is small (`n <= 20`) and exhaustive search with pruning is expected.

## Standard Template in Java

```java
void backtrack(int start, List<Integer> path, List<List<Integer>> result, int[] nums) {
    result.add(new ArrayList<>(path)); // copy!
    for (int i = start; i < nums.length; i++) {
        if (i > start && nums[i] == nums[i - 1]) continue; // skip duplicates
        path.add(nums[i]);
        backtrack(i + 1, path, result, nums);
        path.remove(path.size() - 1);
    }
}
```

## Common Mistakes

- Adding `path` directly to `result` instead of `new ArrayList<>(path)` (all entries end up empty).
- Missing duplicate-skipping (`Arrays.sort` + `if (i > start && nums[i] == nums[i - 1]) continue`).
- Forgetting to unmark `visited[r][c] = false` when returning from a grid DFS branch.

## 3 Interview Tips

1. Draw the recursion tree for a tiny input (`[1, 2, 3]`) to verify branching factor, base case, and `start` index vs `used[]`.
2. State time complexity honestly as `O(branches^depth * work_per_leaf)` (e.g., `O(n * 2^n)` for subsets, `O(n * n!)` for permutations).
3. Sort input first whenever duplicates exist so identical choices are adjacent and easy to skip.
