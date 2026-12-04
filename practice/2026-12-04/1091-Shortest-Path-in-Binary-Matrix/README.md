# 1091. Shortest Path in Binary Matrix

[Official problem](https://leetcode.com/problems/shortest-path-in-binary-matrix/) · **Medium**

## Pattern
Breadth-first search on an eight-direction grid.

## Approach
A cell is a vertex and each of its eight neighboring cells is an edge when that neighbor is inside the matrix and open. BFS guarantees the first distance assigned to a cell is its shortest distance. Initialize the starting cell at distance one because the path length counts visited cells, not moves.

## Complexity
**O(n²) time** and **O(n²) space** for an n-by-n matrix.

## Edge cases
- Start or destination is blocked.
- Single-cell matrix.
- Diagonal-only shortest path.
- Destination is unreachable.

The [Java solution](Solution.java) is checked against fixed examples covering diagonal movement and blocked endpoints.
