# Daily Java Practice — 5 December 2026

Seven focused additions covering interval processing, string dynamic programming, graph traversal, subsequences, and unbounded optimization. Each Java file keeps the LeetCode method signature; its assertion harness is registered in [the repository test registry](../../tests/cases.json).

## Problem index

| LeetCode | Problem | Pattern | Java implementation | Regression test |
|---:|---|---|---|---|
| 56 | [Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Sorting + interval merge | [Solution.java](0056-Merge-Intervals/Solution.java) | [Test](../../tests/cases/sprint-2026-12-05-0056.java) |
| 139 | [Word Break](https://leetcode.com/problems/word-break/) | Prefix DP + HashSet | [Solution.java](0139-Word-Break/Solution.java) | [Test](../../tests/cases/sprint-2026-12-05-0139.java) |
| 200 | [Number of Islands](https://leetcode.com/problems/number-of-islands/) | Iterative DFS + flood fill | [Solution.java](0200-Number-of-Islands/Solution.java) | [Test](../../tests/cases/sprint-2026-12-05-0200.java) |
| 207 | [Course Schedule](https://leetcode.com/problems/course-schedule/) | Topological sorting + BFS | [Solution.java](0207-Course-Schedule/Solution.java) | [Test](../../tests/cases/sprint-2026-12-05-0207.java) |
| 300 | [Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) | Patience sorting + binary search | [Solution.java](0300-Longest-Increasing-Subsequence/Solution.java) | [Test](../../tests/cases/sprint-2026-12-05-0300.java) |
| 322 | [Coin Change](https://leetcode.com/problems/coin-change/) | Unbounded knapsack DP | [Solution.java](0322-Coin-Change/Solution.java) | [Test](../../tests/cases/sprint-2026-12-05-0322.java) |
| 1143 | [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) | 2D DP compressed to one row | [Solution.java](1143-Longest-Common-Subsequence/Solution.java) | [Test](../../tests/cases/sprint-2026-12-05-1143.java) |

## Key ideas and complexity

### Intervals

**56 — Merge Intervals.** Sort by start time. Maintain one active interval; absorb the next interval whenever its start is at most the active end, otherwise emit the active interval and start a new one.  
**Time:** O(n log n). **Extra space:** O(n) for the returned intervals.

### String dynamic programming

**139 — Word Break.** Let `reachable[i]` mean that the prefix ending before index `i` can be segmented. A state becomes reachable when a reachable earlier prefix is followed by a dictionary word. Limiting the look-back to the longest dictionary word avoids checking impossible lengths.  
**Time:** O(n²) expected with hash lookups (substring creation adds character-copying cost). **Space:** O(n + d), where d is dictionary storage.

**1143 — Longest Common Subsequence.** Each DP cell depends on the previous diagonal when characters match, or the maximum of the cell above and left otherwise. Preserve the previous-row value before overwriting the one-dimensional row.  
**Time:** O(mn). **Space:** O(min(m, n)).

### Graph traversal

**200 — Number of Islands.** Start an iterative depth-first search from each unvisited land cell. Mark a cell as water when it is pushed, so every cell enters the stack at most once and recursion depth is avoided.  
**Time:** O(rows × columns). **Space:** O(rows × columns) worst case.

**207 — Course Schedule.** Model each prerequisite as a directed edge. Kahn's algorithm begins with zero-indegree courses and releases dependent courses as prerequisites are completed; all courses can be finished exactly when all vertices are processed.  
**Time:** O(V + E). **Space:** O(V + E).

### Sequence and optimization DP

**300 — Longest Increasing Subsequence.** Maintain the smallest tail value for each increasing-subsequence length. Binary-search the first tail greater than or equal to the current value; this preserves strict-increase semantics.  
**Time:** O(n log n). **Space:** O(n).

**322 — Coin Change.** Let `dp[x]` be the minimum number of coins needed for amount `x`. Process each coin and scan amounts upward so that the same coin can be reused in the current pass.  
**Time:** O(amount × number of coins). **Space:** O(amount).

## Verification

Run the new suites with JDK 17 or newer:

```bash
python scripts/verify_java.py --new-only
```

The repository-wide test registry contains 179 regression cases after this batch. These are deterministic local tests; they do not represent LeetCode submissions or accepted-solution counts.
