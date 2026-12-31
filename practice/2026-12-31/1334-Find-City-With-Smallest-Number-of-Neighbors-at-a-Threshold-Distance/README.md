# 1334. Find the City With the Smallest Number of Neighbors at a Threshold Distance

[LeetCode problem](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/) · [Java solution](Solution.java)

## Approach: Floyd–Warshall

This is an undirected, weighted all-pairs shortest-path problem. Initialize a distance matrix with zero on the diagonal, the minimum direct edge weight between connected cities, and infinity for unreachable pairs.

For every intermediate city (k), relax every pair ((i,j)):

`dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j])`

After the relaxation, count how many other cities are within the threshold for each city. Replace the answer when the count is less than or equal to the best count; using `<=` implements the required greatest-index tie-break.

## Complexity

- Time: (O(V^3)) for Floyd–Warshall plus (O(V^2)) to count reachable cities.
- Space: (O(V^2)) for the distance matrix.

## Correctness notes

- The graph is undirected, so each input edge initializes both matrix directions.
- Parallel edges retain their minimum weight.
- Unreachable pairs stay at infinity and do not count as reachable.
- The diagonal is excluded from each city's count.
- The regression harness covers shortest-path improvement, disconnected graphs, equal-count tie-breaking, parallel edges, singleton input, and malformed edge values.

Run the registered test using `python scripts/verify_java.py --new-only`. Local tests do not claim online judge acceptance.
