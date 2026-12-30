# Graph Practice — 30 December 2026

This dated practice set extends the graph chapter with six standalone Java solutions. The canonical roadmap remains the source of truth for the chapter index; these additional exercises are kept in a dated practice folder so they do not create duplicate catalog entries.

| LeetCode | Problem | Main pattern | Complexity |
|---:|---|---|---|
| 310 | [Minimum Height Trees](https://leetcode.com/problems/minimum-height-trees/) | Repeatedly peel leaves to expose tree centers | O(V + E) time, O(V + E) space |
| 1971 | [Find if Path Exists in Graph](https://leetcode.com/problems/find-if-path-exists-in-graph/) | Disjoint Set Union with path compression and union by size | Near O(E α(V)) time, O(V) space |
| 547 | [Number of Provinces](https://leetcode.com/problems/number-of-provinces/) | BFS across every unvisited matrix component | O(V²) time, O(V) space |
| 785 | [Is Graph Bipartite?](https://leetcode.com/problems/is-graph-bipartite/) | BFS two-coloring across disconnected components | O(V + E) time, O(V) space |
| 802 | [Find Eventual Safe States](https://leetcode.com/problems/find-eventual-safe-states/) | Reverse graph and Kahn's elimination | O(V + E) time, O(V + E) space |
| 684 | [Redundant Connection](https://leetcode.com/problems/redundant-connection/) | DSU cycle detection | Near O(E α(V)) time, O(V) space |

## Verify

The solution and regression-test pairs are registered in `tests/cases.json`. From the repository root:

```bash
python scripts/validate_repository.py
python scripts/verify_java.py --new-only
```

The regression cases cover tree centers, disconnected components, duplicate edges, self-loops, cycles, invalid vertex IDs, malformed dimensions, and empty graphs. They are local deterministic tests; they do not claim online judge acceptance.

## Study sequence

1. Start with connectivity using DSU (1971), then count connected components (547).
2. Use BFS coloring to reason about partitions (785).
3. Contrast a normal cycle with vertices that can eventually reach a terminal node (802).
4. Use reverse-edge reasoning to remove leaves in a tree (310).
5. Finish with DSU cycle detection (684), comparing it with DFS-based cycle detection in the graph chapter.
