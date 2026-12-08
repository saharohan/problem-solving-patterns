# Linked List Cycle

Determine whether a linked list contains a cycle.

## 📌 Key Idea

Use two pointers moving at different speeds to detect a cycle.

- `slow` moves one node at a time.
- `fast` moves two nodes at a time.

Continue moving both pointers while `fast` and `fast.next` are not `null`.

- If the pointers meet, a cycle exists.
- If `fast` reaches `null` or `fast.next` becomes `null`, the list has no cycle.

## 📌 Why this approach

If a cycle exists, the fast pointer eventually catches up with the slow pointer because both pointers are moving within the same loop.

If no cycle exists, the fast pointer eventually reaches the end of the linked list.

This avoids the need for additional memory to track visited nodes.

## 📌 Pattern

Linked List → Fast & Slow Pointers → Floyd's Cycle Detection

## 📌 Complexity

- Time: `O(n)` — each pointer traverses the linked list at a constant rate.
- Space: `O(1)` — only two pointers are maintained.

## 📌 Notes

- The loop condition `fast != null && fast.next != null` prevents null-pointer exceptions when advancing the fast pointer.
- Pointer comparison uses reference equality (`==`), not node-value equality.
- The algorithm works even when the cycle begins somewhere in the middle of the linked list.
