# Reverse Linked List

Reverse a singly linked list and return the new head.

## 📌 Key Idea

Use three pointers to reverse the links iteratively.

- `prev` tracks the previously processed node and initially points to `null`.
- `curr` tracks the current node being processed.
- `next` temporarily stores the next node to avoid losing access to the remaining list.

For each iteration:

1. Store `curr.next` in `next`.
2. Reverse the current node's pointer using `curr.next = prev`.
3. Move `prev` to `curr`.
4. Move `curr` to `next`.

Continue until `curr` becomes `null`.

At the end, `prev` points to the new head of the reversed list.

## 📌 Why this approach

A singly linked list only provides forward references.

Reversing a link without first saving the next node would break access to the remaining nodes.

The three-pointer technique preserves the remaining list while reversing one connection at a time.

## 📌 Pattern

Linked List → Pointer Manipulation → Iterative Reversal

## 📌 Complexity

- Time: `O(n)` — each node is visited exactly once.
- Space: `O(1)` — only three pointers are maintained.

## 📌 Notes

- Always save `curr.next` before changing the current node's link.
- Initialize `prev` to `null` because the original head becomes the new tail.
- After the loop, return `prev`, not `curr`, because `curr` becomes `null`.
