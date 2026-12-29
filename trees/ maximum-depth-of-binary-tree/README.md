# Maximum Depth of Binary Tree

Given the root of a binary tree, return its maximum depth — the number of nodes along the longest path from the root node down to a leaf node.

## 📌 Key Idea

Use recursive DFS to calculate the depth of the left and right subtrees.

For every node:
1. If the node is `null`, return `0`.
2. Recursively calculate the left subtree depth.
3. Recursively calculate the right subtree depth.
4. Return `1 + max(left, right)`.

The current node contributes one level to the maximum depth.

## 📌 Why this approach

The maximum depth of a binary tree depends on the deeper of its two subtrees.

Recursion naturally breaks the problem into smaller subproblems, allowing each subtree to return its depth independently.

## 📌 Pattern

Binary Tree → DFS → Recursion → Tree Traversal

## 📌 Complexity

- **Time Complexity:** O(n) — Each node is visited exactly once.
- **Space Complexity:** O(h) — Recursive call stack, where `h` is the height of the tree. Worst case O(n) for a skewed tree and O(log n) for a balanced tree.
