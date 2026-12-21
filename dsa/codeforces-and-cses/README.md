# Codeforces and CSES

**Priority:** Timed Practice & Problem Solving Speed

## What This Folder Is

Competitive programming and CSES problem-set practice to build implementation speed, math/constructive intuition, and live contest composure alongside interview DSA.

## Year Plan

- **CSES Problem Set** (free, ordered by topic): Work through *Introductory Problems*, *Sorting and Searching*, *Dynamic Programming*, *Graph Algorithms*, and *Tree Algorithms* first (aim for 3–5 sections in the year). Do *Range Queries*, *Mathematics*, and *String Algorithms* later.
- **Codeforces:**
  - Months 1–4: Rated 800 problems by tag (implementation, math, greedy, brute force, strings).
  - Months 5–8: Rated 1000–1400 problems by tag (binary search, two pointers, sortings, constructive algorithms, DP, graphs).
  - Months 9–12: Live Div. 3 and Div. 4 rounds, then upsolve every unfinished problem.
  - Target: ~100–150 Codeforces problems over the year, plus CSES sections.

## Standard Fast I/O Template in Java

```java
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
StringTokenizer st = new StringTokenizer(br.readLine());
StringBuilder out = new StringBuilder();
```

*(Name Codeforces solutions `CF_<Number>_<Title>.java`, e.g., `CF_4A_Watermelon.java`, and CSES solutions `CSES_<Title>.java`.)*

## Common Mistakes

- Using `Scanner` and `System.out.println` inside tight loops, causing Time Limit Exceeded (use `BufferedReader` + `StringBuilder`).
- Using `Arrays.sort(int[])` on adversarial inputs (Quicksort worst case is O(n^2) on primitives—shuffle or sort `Integer[]` / `ArrayList`).
- Using `int` instead of `long` when sums or constraints reach `10^9`–`10^18`.

## 3 Contest / Interview Tips

1. Read constraints (`n <= 10^5` vs `10^3` vs `20`) before picking an algorithm; constraints reveal the intended Big-O.
2. Always test boundary inputs (`n = 1`, all equal elements, max values) before submitting.
3. Upsolving the very next problem you couldn't solve in a contest produces more growth than solving ten easy problems.
