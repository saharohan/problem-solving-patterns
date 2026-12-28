# Invert Binary Tree

Invert a binary tree by swapping the left and right children of every node.

## 📌 Key Idea

Use recursive Depth-First Search (DFS) to traverse the tree and swap the children of each node.

For every node:

1. Check whether the current node is `null`. If so, return `null`.
2. Store the left child temporarily.
3. Assign the right child to the left pointer.
4. Assign the stored left child to the right pointer.
5. Recursively invert the left subtree.
6. Recursively invert the right subtree.

Return the original root after all subtrees have been inverted.

## 📌 Why this approach

A binary tree can be inverted by independently swapping the children of every node.

Recursion naturally handles this because each subtree follows the same inversion logic.

The operation modifies the existing tree in place without creating additional tree nodes.

## 📌 Pattern

Binary Tree → DFS → Recursion → In-Place Tree Modification

## 📌 Complexity

Let `n` be the number of nodes and `h` be the height of the tree.

- Time: `O(n)` — every node is visited exactly once.
- Auxiliary Space: `O(h)` — recursion call stack.
- Worst-case auxiliary space: `O(n)` for a completely skewed tree.
- Balanced-tree auxiliary space: `O(log n)`.

## 📌 Notes

- The base case prevents recursive calls on null nodes.
- Swap the children before recursively processing the subtrees.
- The original tree is modified in place.
- No additional tree nodes or data structures are required.
