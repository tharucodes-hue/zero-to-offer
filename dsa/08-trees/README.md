# 08. Trees

**Priority:** P1

## What the Pattern Is

Binary trees and Binary Search Trees (BSTs) are recursive hierarchical structures. Most problems decompose into either **DFS** (preorder/inorder/postorder returning values from subtrees or tracking global state) or **BFS** (level-order traversal with a queue).

## When to Use It

- **DFS (Postorder):** Computing height, diameter, balanced check, LCA, or max path sum from left/right results.
- **DFS (Preorder / Inorder):** Top-down state passing, BST validation (`min < val < max`), or sorted order in BST.
- **BFS (Level Order):** Depth-by-depth views, zigzag traversal, or shortest root-to-leaf path.

## Standard Template in Java

```java
// DFS height / bottom-up pattern
int maxDepth(TreeNode root) {
    if (root == null) return 0;
    int left = maxDepth(root.left);
    int right = maxDepth(root.right);
    return 1 + Math.max(left, right);
}
```

## Common Mistakes

- Returning a global path value instead of the single-branch value in recursion (e.g., Diameter or Max Path Sum).
- Validating a BST by checking only `node.left.val < node.val < node.right.val` instead of passing `(min, max)` bounds.
- Using `Integer.MIN_VALUE` / `Integer.MAX_VALUE` as BST bounds when node values can equal `Integer.MIN_VALUE` (use `long` or `Integer` `null` bounds).

## 3 Interview Tips

1. Decide early: does each node need information from its **parent** (top-down parameter) or its **children** (bottom-up return value)?
2. State space complexity carefully: O(h) recursion stack, where `h` is `O(log n)` balanced and `O(n)` skewed.
3. For BST problems, remember inorder traversal produces sorted order.
