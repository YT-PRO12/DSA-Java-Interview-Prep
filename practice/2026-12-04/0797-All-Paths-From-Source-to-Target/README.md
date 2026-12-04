# 797. All Paths From Source to Target

[Official problem](https://leetcode.com/problems/all-paths-from-source-to-target/) · **Medium**

## Pattern
Depth-first search with backtracking.

## Approach
Start the path at node 0. For each outgoing edge, append its destination, recursively explore it, then remove it before trying the next edge. When the final node is reached, copy the current path into the result; copying is essential because the working list is reused.

The input is a directed acyclic graph, so no cycle-detection set is required.

## Complexity
Let `P` be the number of returned paths and `V` the number of vertices. Time is proportional to the total size of the output, with **O(V)** auxiliary recursion/path space.

## Edge cases
- Direct edge from source to target.
- Multiple distinct paths.
- A node has no path to the target.
- Several paths share a prefix.

The [Java solution](Solution.java) is checked against exact path sets from small DAGs.
