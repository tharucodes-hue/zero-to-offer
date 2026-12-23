# 01. Arrays and Hashing

**Priority:** P1

## What the Pattern Is

Arrays store elements contiguously in memory for O(1) index access, while hash tables (`HashMap`, `HashSet`) trade O(n) extra space for O(1) average lookup, insertion, and frequency counting. Combining array scans with hashing eliminates nested loops and turns many O(n^2) brute-force checks into single-pass O(n) solutions.

## Java Collections Primer (Read Before HashMap Problems)

Before jumping into HashMap-heavy problems, make sure you are comfortable with these standard `java.util` interfaces and implementations:

| Structure | Java Class | Average Ops | When to Use |
|---|---|---|---|
| Dynamic array | `ArrayList<T>` | O(1) get/append | Resizable lists, returning variable-size results |
| Hash table | `HashMap<K, V>` | O(1) get/put | Frequency maps, index lookup (`map.getOrDefault`, `computeIfAbsent`) |
| Hash set | `HashSet<T>` | O(1) add/contains | Deduplication, O(1) membership checks |
| Ordered map | `LinkedHashMap<K, V>` | O(1) get/put | Preserving insertion or access order (LRU Cache) |
| Sorted map | `TreeMap<K, V>` | O(log n) | Range queries, `floorKey` / `ceilingKey` |
| Stack / Queue | `ArrayDeque<T>` | O(1) push/pop/poll | Prefer over legacy `Stack` and `LinkedList` |

## When to Use It

- You need to check membership, duplicates, or complements quickly (e.g., `target - x`).
- You need frequency counts or grouping by a canonical key (e.g., sorted string or frequency signature).
- You are solving in-place array rearrangements, interval merges, or matrix traversals.

## Standard Template in Java

```java
// Frequency map / complement lookup pattern
Map<Integer, Integer> seen = new HashMap<>();
for (int i = 0; i < nums.length; i++) {
    int need = target - nums[i];
    if (seen.containsKey(need)) {
        return new int[] { seen.get(need), i };
    }
    seen.put(nums[i], i);
}
```

## Common Mistakes

- Modifying a list or matrix while iterating without tracking shifted indices or boundaries.
- Assuming `HashMap` preserves insertion order (use `LinkedHashMap` when order matters).
- Forgetting integer overflow when computing running products or sums (`long` vs `int`).

## 3 Interview Tips

1. Clarify whether the array can contain duplicates, negative numbers, or zero, and whether modifying the input in place is allowed.
2. State the O(n^2) nested-loop brute force first, then explain how a `HashMap` or sorting brings it to O(n) or O(n log n).
3. In Java, prefer `Arrays.equals` for array comparison and `int[26]` over `HashMap<Character, Integer>` when input is restricted to lowercase English letters.
