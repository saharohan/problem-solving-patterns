# Time Based Key-Value Store

Design a key-value store that supports storing multiple values for the same key at different timestamps and retrieving the most recent value at or before a given timestamp.

## 📌 Key Idea

Use a `HashMap` to maintain the timestamped history of each key and binary search to retrieve the appropriate value.

**Data storage:**

- The `HashMap` stores each key mapped to a list of `Data` objects.
- Each `Data` object contains a timestamp and its corresponding value.
- New entries are appended to the list in timestamp order.

**Retrieval using binary search:**

For a given key and requested timestamp:

1. Check whether the key exists. If not, return an empty string.
2. Retrieve the timestamp history associated with the key.
3. Apply binary search to find the rightmost entry whose timestamp is less than or equal to the requested timestamp.
4. Store the matching value and continue searching to the right for a potentially newer valid timestamp.
5. Return the latest valid value, or an empty string if no matching timestamp exists.

## 📌 Why this approach

A key can have multiple historical values, so retrieving a value requires identifying the latest entry that does not exceed the requested timestamp.

Since timestamps are stored in sorted order, binary search avoids scanning the entire history.

The `HashMap` provides efficient key lookup, while binary search provides efficient timestamp lookup within each key's history.

## 📌 Pattern

HashMap → Grouped Historical Data → Binary Search → Rightmost Valid Element

## 📌 Complexity

Let `n` be the number of timestamped entries for a particular key.

- `set()`: `O(1)` amortized.
- `get()`: `O(log n)` — binary search within the key's history.
- Space: `O(N)` — stores all timestamped entries across all keys.

## 📌 Notes

- The binary search finds the rightmost timestamp that is less than or equal to the requested timestamp.
- Updating `answer` and moving `low = mid + 1` ensures the search continues toward the latest valid entry.
- The implementation relies on timestamps being provided in strictly increasing order for each key, as guaranteed by the standard problem constraints.
