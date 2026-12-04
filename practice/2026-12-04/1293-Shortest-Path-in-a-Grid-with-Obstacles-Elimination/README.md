# 1293. Shortest Path in a Grid with Obstacles Elimination

[Official problem](https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination/) · **Hard**

## Pattern
Breadth-first search with a remaining-resource state.

## Approach
A BFS state contains the cell, obstacles still available for elimination, and the number of steps. At a cell, a state with more remaining eliminations dominates one with fewer remaining eliminations at the same or later BFS depth. Keep the greatest remaining budget seen for every cell and discard states that do not improve it.

The queue is processed in increasing path length, so the first destination reached is optimal.

## Complexity
The state space is bounded by **O(rows × columns × (k + 1))**; each state has four transitions. The implementation stores the best remaining budget per cell to prune dominated visits.

## Edge cases
- Single-cell grid.
- No path even with the available budget.
- A shortest path requires eliminating an obstacle.
- A cell is reached later with fewer remaining eliminations.

The [Java solution](Solution.java) is checked against fixed grid examples.
