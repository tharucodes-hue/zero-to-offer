# Progress Tracker

- **Independently Solved (Badge Count):** 3
- **Attempted (In Progress, Excluded from Badge):** 0
- **Total Solution Files:** 3

## Breakdown by Status

| Status | Count | Counts Toward Badge? |
|---|---|---|
| Attempted | 0 | No |
| Solved independently | 3 | Yes |
| Re-solved after one week | 0 | Yes |
| Interview-ready | 0 | Yes |

## Solved by Difficulty

| Difficulty | Independently Solved | Attempted |
|---|---|---|
| Easy | 3 | 0 |
| Medium | 0 | 0 |
| Hard | 0 | 0 |

## Solved by Topic

| Topic | Independently Solved | Attempted |
|---|---|---|
| [01-arrays-and-hashing](dsa/01-arrays-and-hashing/) | 3 | 0 |
| [02-two-pointers](dsa/02-two-pointers/) | 0 | 0 |
| [03-sliding-window-and-prefix-sums](dsa/03-sliding-window-and-prefix-sums/) | 0 | 0 |
| [04-binary-search](dsa/04-binary-search/) | 0 | 0 |
| [05-strings](dsa/05-strings/) | 0 | 0 |
| [06-linked-lists](dsa/06-linked-lists/) | 0 | 0 |
| [07-stacks-and-queues](dsa/07-stacks-and-queues/) | 0 | 0 |
| [08-recursion-and-backtracking](dsa/08-recursion-and-backtracking/) | 0 | 0 |
| [09-trees](dsa/09-trees/) | 0 | 0 |
| [10-heaps](dsa/10-heaps/) | 0 | 0 |
| [11-tries](dsa/11-tries/) | 0 | 0 |
| [12-graphs](dsa/12-graphs/) | 0 | 0 |
| [13-dynamic-programming](dsa/13-dynamic-programming/) | 0 | 0 |
| [14-greedy](dsa/14-greedy/) | 0 | 0 |
| [15-bit-manipulation-and-math](dsa/15-bit-manipulation-and-math/) | 0 | 0 |
| [16-design](dsa/16-design/) | 0 | 0 |
| [17-concurrency](dsa/17-concurrency/) | 0 | 0 |
| [18-sql](dsa/18-sql/) | 0 | 0 |
| [codeforces-and-cses](dsa/codeforces-and-cses/) | 0 | 0 |
| [gfg](dsa/gfg/) | 0 | 0 |

## Last 10 Independently Solved

| Date Solved | Problem | Platform | Difficulty | Status | Topic | Solution |
|---|---|---|---|---|---|---|
| 2026-12-21 | Valid Anagram | LeetCode #242 | Easy | Solved independently | 01-arrays-and-hashing | [0242_ValidAnagram.java](dsa/01-arrays-and-hashing/solutions/0242_ValidAnagram.java) |
| 2026-12-21 | Contains Duplicate | LeetCode #217 | Easy | Solved independently | 01-arrays-and-hashing | [0217_ContainsDuplicate.java](dsa/01-arrays-and-hashing/solutions/0217_ContainsDuplicate.java) |
| 2026-12-21 | Two Sum | LeetCode #1 | Easy | Solved independently | 01-arrays-and-hashing | [0001_TwoSum.java](dsa/01-arrays-and-hashing/solutions/0001_TwoSum.java) |

## How to Update

Each `.java` header comment under `dsa/<topic>/solutions/` uses `Status:` with one of four values:
- `Attempted` (in progress or needed hints — excluded from the solved badge)
- `Solved independently` (solved from scratch without help — counted in the badge)
- `Re-solved after one week` (re-solved cleanly a week later — counted in the badge)
- `Interview-ready` (can explain, code, test, and analyze out loud — counted in the badge)

After adding or updating solution files, run:

```bash
python scripts/update_progress.py
```

This scans every `dsa/*/solutions/*.java` header comment, regenerates `PROGRESS.md`, and updates the solved-count badge in `README.md` with independently solved problems only.
