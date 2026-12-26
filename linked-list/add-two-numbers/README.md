# Add Two Numbers

Add two non-negative integers represented by two linked lists, where each node contains a single digit and the digits are stored in reverse order.

## 📌 Key Idea

Use a dummy node and traverse both linked lists simultaneously while maintaining a carry.

For each iteration:

1. Initialize `sum` with the previous carry.
2. Add the current digit from `l1`, if available.
3. Add the current digit from `l2`, if available.
4. Calculate the new carry using `sum / 10`.
5. Calculate the current digit using `sum % 10`.
6. Create a new node containing the resulting digit and attach it to the result list.
7. Move the current pointer forward.

Continue while either linked list has remaining nodes or a carry still exists.

Return `dummy.next` as the resulting linked list.

## 📌 Why this approach

Since the digits are stored in reverse order, addition can be performed directly from the head of both linked lists, starting with the least significant digits.

Maintaining a carry handles sums greater than or equal to 10.

The dummy node simplifies result-list construction without requiring special handling for the first digit.

## 📌 Pattern

Linked List → Two Pointers → Digit-by-Digit Addition → Carry Management

## 📌 Complexity

Let `m` and `n` represent the lengths of the two linked lists.

- Time: `O(max(m, n))` — each node is processed once.
- Space: `O(max(m, n))` — the result list stores the calculated digits.

## 📌 Notes

- Initialize `sum` with the previous carry during every iteration.
- Use `sum / 10` to calculate the new carry.
- Use `sum % 10` to extract the current digit.
- Continue processing even after both lists end if a carry remains.
- The input lists are not modified; new nodes are created for the result.

