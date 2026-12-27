# Graphs

[Roadmap](../README.md) · [Repository guide](../../README.md)

Model relationships as vertices and edges, then traverse connected vertices with adjacency lists, queues, and stacks.

## Concepts Covered

- Vertices, edges, paths, cycles, and connected components
- Directed, undirected, and weighted graph vocabulary
- Adjacency matrix, adjacency list, and edge list
- Breadth-first search and depth-first search
- Visited state, parent tracking, and disconnected graphs
- Directed-cycle detection with three-state DFS coloring
- Topological ordering, directed acyclic graphs, and indegrees

## Problem Index

| # | LeetCode | Problem | Difficulty | Pattern | Solution |
|---:|---:|---|---|---|---|
| 1 | 210 | [Course Schedule II](https://leetcode.com/problems/course-schedule-ii/) | Medium | Directed graph / Topological sorting (Kahn's algorithm) | [Java](0210-Course-Schedule-II/Solution.java) |

## Representation and Traversal

A graph is G = (V, E): vertices are entities and edges describe relationships. An undirected edge (u, v) is stored in both adjacency lists; a directed edge is stored only from its source. A weighted graph additionally stores a cost for each edge.

| Representation | Space | Edge lookup | Typical use |
|---|---:|---:|---|
| Adjacency matrix | O(V²) | O(1) | Dense graphs and frequent edge checks |
| Adjacency list | O(V + E) | O(degree(v)) | Sparse graphs and neighbor traversal |
| Edge list | O(E) | O(E) | Storing or sorting all edges |

**BFS** uses a queue to visit vertices level by level. Mark vertices when enqueued so each enters the queue once. **DFS** uses a stack (or recursion) to explore one path before backtracking. With adjacency lists, both take O(V + E) time and O(V) auxiliary space. For disconnected graphs, start a new traversal at every unvisited vertex.

**Topological sorting** orders a directed acyclic graph so every prerequisite appears before its dependent vertex. Kahn's algorithm repeatedly removes zero-indegree vertices; if fewer than V vertices are emitted, a directed cycle remains.

**Directed cycle detection** uses three-state DFS coloring: unvisited, active, and complete. An edge to an active vertex proves a cycle; an edge to a completed vertex does not. The implementation is iterative to avoid recursion-depth limits.

## Java Examples

| File | Focus |
|---|---|
| [GraphAdjacencyList.java](GraphAdjacencyList.java) | Undirected adjacency-list construction |
| [GraphBFS.java](GraphBFS.java) | Queue-based breadth-first traversal |
| [GraphTraversal.java](GraphTraversal.java) | Iterative DFS and directed/undirected cycle detection |

## Learning Progression

1. Represent vertices and edges with an adjacency list
2. Build an undirected graph from an edge list
3. Trace BFS with a queue and mark vertices when enqueued
4. Trace iterative DFS with a stack
5. Detect a cycle in an undirected graph and visit every component
6. Order courses in a directed acyclic graph with Kahn's algorithm
7. Detect directed cycles with active and completed DFS states

## Interview Essentials

- For an undirected edge (u, v), insert both v in adj[u] and u in adj[v].
- Mark a vertex visited when enqueuing it in BFS so it enters the queue once.
- In undirected cycle detection, ignore only the edge back to the current vertex's parent.
- Run traversal from every unvisited vertex when the graph may be disconnected.
- With adjacency lists, BFS and DFS take O(V + E) time and O(V) auxiliary space.
- Topological sorting repeatedly emits zero-indegree vertices; residual vertices indicate a directed cycle.
- In directed DFS, an edge to an active vertex proves a cycle; an edge to a completed vertex does not.

## Learning Outcomes

Construct directed and undirected graphs, trace BFS/DFS, detect cycles in both graph types, and derive topological orders for directed acyclic graphs.

## Related Practice

Counts reflect files in this repository, not verified LeetCode acceptances. See the [validation report](../../docs/VALIDATION.md) for the verification scope.
