# Remove Nth Node From End of List

Remove the Nth node from the end of a singly linked list and return the updated list.

## 📌 Key Idea

Use two pointers, `fast` and `slow`, along with a dummy node to maintain a fixed gap between them.

- Create a dummy node pointing to the original head.
- Initialize both pointers at the dummy node.
- Move the fast pointer `n + 1` steps ahead to establish the required gap.
- Move both pointers one node at a time until `fast` reaches `null`.
- At this point, `slow` points to the node immediately before the target node.
- Remove the target node by updating `slow.next`.
- Return `dummy.next` as the updated head.

## 📌 Why this approach

A straightforward approach calculates the linked-list length first and then traverses again to locate the target node.

The two-pointer approach maintains a fixed distance between the pointers, allowing the target node to be identified in a single traversal.

The dummy node also handles edge cases, including removing the original head, without requiring separate logic.

## 📌 Pattern

Linked List → Two Pointers → Fixed Gap → Dummy Node

## 📌 Complexity

- Time: `O(n)` — the list is traversed once.
- Space: `O(1)` — only a constant number of pointers are maintained.

## 📌 Notes

- Move `fast` exactly `n + 1` steps ahead to position `slow` immediately before the target node.
- The dummy node handles removal of the original head.
- Update `slow.next` to skip the target node.
- The solution assumes `n` is valid for the given list length.
