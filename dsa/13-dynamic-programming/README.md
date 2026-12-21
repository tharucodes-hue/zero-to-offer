# 13. Dynamic Programming

**Priority:** P1

## What the Pattern Is

Dynamic Programming (DP) solves optimization or counting problems with **overlapping subproblems** and **optimal substructure** by caching subproblem answers—either top-down (recursion + memoization) or bottom-up (tabulation, often space-optimized).

## When to Use It

- Counting the number of ways, or finding min/max cost/length/profit over sequential choices.
- Subproblems repeat across a recursion tree (unlike backtracking, where you must enumerate every actual path).
- Common families: 1D DP, Grid DP, 0/1 & Unbounded Knapsack, LCS/Edit Distance, LIS, Stock states, Interval DP.

## Standard Template in Java

```java
// Bottom-up 1D DP (e.g., Coin Change minimum coins)
int[] dp = new int[amount + 1];
Arrays.fill(dp, amount + 1);
dp[0] = 0;
for (int a = 1; a <= amount; a++) {
    for (int coin : coins) {
        if (coin <= a) {
            dp[a] = Math.min(dp[a], dp[a - coin] + 1);
        }
    }
}
```

## Common Mistakes

- Iterating forward instead of backward in 1D space-optimized 0/1 Knapsack (turns 0/1 into unbounded).
- Using `0` as the sentinel for impossible/uncomputed memo values when `0` is a valid answer (use `-1` or `Integer[][]`).
- Mixing up outer vs inner loop order in coin combinations vs permutations.

## 3 Interview Tips

1. Always define the **DP state in plain English** first (e.g., "`dp[i]` = max money from houses `0..i`").
2. Start with the recurrence (recursion + memo), verify base cases, and only then convert to bottom-up or optimize space.
3. Explain time and space as `(number of states) * (transitions per state)`.
