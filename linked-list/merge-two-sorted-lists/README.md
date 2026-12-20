
# Merge Two Sorted Lists

Merge two sorted linked lists into a single sorted linked list by reusing the existing nodes.

## 📌 Key Idea

Use a dummy node and a current pointer to construct the merged list.

- Create a dummy node to serve as the starting point of the merged list.
- Maintain a `current` pointer to track where the next node should be attached.
- Compare the values of both list heads.
- Attach the smaller node to `current.next`.
- Advance the pointer of the list from which the node was selected.
- Move `current` forward after each attachment.
- Once one list is exhausted, attach the remaining nodes of the other list directly.

Return `dummy.next` to get the actual merged list without including the dummy node.

## 📌 Why this approach

Both input lists are already sorted, so comparing their current nodes is sufficient to determine which node belongs next in the merged list.

The dummy node eliminates special handling for the first node and simplifies list construction.

Reusing existing nodes avoids allocating new nodes for the merged result.

## 📌 Pattern

Linked List → Two Pointers → Dummy Node

## 📌 Complexity

Let `m` and `n` represent the lengths of the two input lists.

- Time: `O(m + n)` — each node is processed at most once.
- Auxiliary Space: `O(1)` — the existing nodes are reused without additional data structures.

## 📌 Notes

- Use `<=` to select the first list's node when values are equal.
- The dummy node simplifies handling the initial connection.
- Attach the remaining list directly once either input list becomes empty.
- Return `dummy.next`, not the dummy node itself.
