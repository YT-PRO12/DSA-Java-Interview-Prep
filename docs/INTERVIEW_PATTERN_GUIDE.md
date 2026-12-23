# Interview pattern selection guide

Use the input constraints and required output to choose a technique before
writing code. A pattern is a reasoning tool, not a substitute for proving
correctness.

| Signal in the problem | First pattern to consider | Invariant to explain |
| --- | --- | --- |
| Find a pair or count occurrences | Hash map / set | What information has already been seen |
| Sorted input or pair from both ends | Two pointers | Why moving one pointer cannot discard an answer |
| Contiguous range with a condition | Sliding window / prefix sum | What the current window or prefix represents |
| Search over a sorted range | Binary search | Which half is impossible after each comparison |
| Repeated subproblems with optimal substructure | Dynamic programming | State meaning and transition |
| Generate all valid configurations | Backtracking | Choice, constraint, undo, and pruning |
| Next greater/smaller element | Monotonic stack | Why removed elements cannot be useful again |
| Top K / repeated minimum or maximum | Heap | What the heap contains after each operation |
| Hierarchical relationships | DFS / BFS | Visited-state and frontier semantics |

## A reliable interview sequence

1. Restate the input, output, and constraints.
2. Give a simple correct baseline.
3. Identify the bottleneck and state the optimization.
4. Define the loop invariant or DP state.
5. Dry-run an ordinary case and a boundary case.
6. State time and auxiliary-space complexity separately.
7. Mention mutation, overflow, and invalid-input assumptions.

Do not choose sliding window for a non-monotonic condition without proving that
shrinking the window is safe. Do not use binary search on an answer until the
feasibility predicate is monotonic.