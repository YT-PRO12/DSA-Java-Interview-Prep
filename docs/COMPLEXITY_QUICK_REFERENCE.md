# Complexity quick reference

Complexity should describe how resource use grows with input size. State the
input variable and auxiliary space explicitly.

| Operation / structure | Typical time | Notes |
| --- | --- | --- |
| Array index access | O(1) | Direct offset |
| Full array traversal | O(n) | One visit per element |
| Nested full traversals | O(n²) | Two dimensions each scale with n |
| Binary search | O(log n) | Requires a monotonic search space |
| HashMap lookup / insert | O(1) average | Worst-case behavior differs |
| Sorting comparison data | O(n log n) | Algorithm and stability depend on API |
| Tree DFS / BFS | O(V + E) | Visit vertices and edges |
| Heap insert / remove top | O(log n) | Peek is O(1) |
| Merge sort | O(n log n) | Auxiliary storage is typically O(n) |

## Java space-accounting reminders

- A returned array is output space; explain whether the interviewer counts it.
- Recursive calls consume stack space.
- A `HashMap`, `HashSet`, or queue is auxiliary memory unless it is the output.
- In-place means constant auxiliary storage, not zero memory usage.

Avoid reporting only the time complexity when an algorithm uses a large
temporary structure.