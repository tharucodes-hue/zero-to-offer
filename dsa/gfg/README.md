# GeeksforGeeks Practice

**Priority:** P1–P2 (Supplementary)

## What This Folder Is

A curated ~50-problem GeeksforGeeks (GFG) practice set covering classic interview problems that are common in Indian campus placements and service/product OAs—such as Allocate Minimum Pages, Rat in a Maze, Boundary/View Tree Traversals, Kosaraju's SCC, and Matrix Chain Multiplication.

## When to Use It

- Alongside the corresponding LeetCode topic folder once you finish the core problems there.
- When preparing for OAs or interviews (e.g., Goldman Sachs, JPMorgan, Amazon) that ask classic GFG-style tree views, greedy scheduling, or MCM DP problems.

## Solution Naming Convention

Use the `GFG_` prefix and camelCase title:
- Example: `GFG_Kadane.java`, `GFG_AllocateMinimumPages.java`

## Common Mistakes

- Searching by problem number on GFG (GFG uses slightly different names/IDs across sheets—always search by title).
- Ignoring 1-based vs 0-based indexing differences in GFG driver code.
- Forgetting `long` return types in GFG array/inversion count problems (`Count Inversions`).

## 3 Interview Tips

1. Pair GFG tree view problems (Top/Bottom/Boundary) with clean BFS/DFS invariants so you don't memorize code.
2. Treat `Allocate Minimum Number of Pages` and `Painter's Partition` as the exact same "binary search on the answer" template.
3. For classic DP (`Rod Cutting`, `Matrix Chain Multiplication`, `Egg Dropping`), write the recursive memoized state first before converting to loops.
