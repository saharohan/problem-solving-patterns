# Same Tree

Given the roots of two binary trees, determine whether they are structurally identical and contain the same node values.

## 📌 Key Idea

Use recursive DFS to compare corresponding nodes in both trees.

1. If both nodes are `null`, return `true`.
2. If only one node is `null`, return `false`.
3. If their values differ, return `false`.
4. Recursively compare their left subtrees and right subtrees.
5. Both comparisons must return `true`.

## 📌 Why this approach

Two binary trees are identical only when:

- Their structures are the same.
- Their corresponding node values are equal.

Recursive DFS checks both conditions at every corresponding position.

## 📌 Pattern

Binary Tree → DFS → Recursion → Tree Comparison

## 📌 Complexity

- **Time Complexity:** O(n) — Each corresponding node pair is visited at most once, where n is the number of nodes in the smaller tree. In the worst case, both trees have the same structure and size.
- **Space Complexity:** O(h) — Recursive call stack, where h is the maximum recursion depth. Worst case O(n) for a skewed tree.
