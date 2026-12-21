# 06. Linked Lists

**Priority:** P1

## What the Pattern Is

Linked lists store nodes chained by `next` (and optionally `prev`) pointers rather than contiguous memory. Key techniques are dummy head nodes to simplify edge cases, fast/slow (Floyd's) pointers for midpoints and cycles, and in-place pointer reversal.

## When to Use It

- Reversing a list or k-group, merging sorted lists, or reordering nodes in O(1) extra space.
- Detecting cycles, finding cycle entry points, or locating the middle/Nth-from-end node in one pass.
- Combining a `HashMap` with a doubly linked list for O(1) LRU/LFU cache operations.

## Standard Template in Java

```java
// Iterative reversal with dummy/prev pointer
ListNode prev = null, curr = head;
while (curr != null) {
    ListNode next = curr.next;
    curr.next = prev;
    prev = curr;
    curr = next;
}
return prev;
```

## Common Mistakes

- Losing the reference to `curr.next` before reassigning `curr.next = prev`.
- NullPointerException when advancing `fast.next.next` without checking `fast != null && fast.next != null`.
- Forgetting to disconnect the tail or handle single-node/empty lists (use a `dummy` node).

## 3 Interview Tips

1. Draw 3 nodes and trace every pointer reassignment step by step before coding.
2. Use a `dummy` node whenever the head itself might change or be deleted.
3. Ask whether modifying node pointers in place is allowed versus creating new nodes.
