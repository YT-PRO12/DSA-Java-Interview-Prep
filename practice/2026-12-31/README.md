# Graph Practice — 31 December 2026

This session adds an all-pairs shortest-path exercise to complement the BFS, DFS, topological sorting, and disjoint-set practice.

| LeetCode | Problem | Pattern | Complexity |
|---:|---|---|---|
| 1334 | [Find the City With the Smallest Number of Neighbors at a Threshold Distance](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/) | Floyd–Warshall / All-pairs shortest paths | O(V³) time, O(V²) space |

The solution and deterministic regression harness are registered in `tests/cases.json`. The test covers unreachable vertices, tie-breaking, parallel edges, an indirect shortest path, and invalid inputs.

From the repository root:

```bash
python scripts/validate_repository.py
python scripts/verify_java.py --new-only
```

This is local verification only; it does not submit to LeetCode or assert acceptance.
