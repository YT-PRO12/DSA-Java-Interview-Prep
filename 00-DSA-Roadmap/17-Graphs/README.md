# Graphs

[Roadmap](../README.md) · [Repository guide](../../README.md)

Model relationships as vertices and edges, then traverse connected vertices with adjacency lists, queues, and stacks.

## Concepts Covered

- Vertices, edges, paths, cycles, and connected components
- Directed, undirected, and weighted graph vocabulary
- Adjacency matrix, adjacency list, and edge list
- Breadth-first search and depth-first search
- Visited state, parent tracking, and disconnected graphs

## Problem Index

This chapter teaches graph fundamentals through the runnable Java examples below; The chapter includes focused LeetCode examples alongside the core graph fundamentals.

## Representation and Traversal

A graph is G = (V, E): vertices are entities and edges describe relationships. An undirected edge (u, v) is stored in both adjacency lists; a directed edge is stored only from its source. A weighted graph additionally stores a cost for each edge.

| Representation | Space | Edge lookup | Typical use |
|---|---:|---:|---|
| Adjacency matrix | O(V²) | O(1) | Dense graphs and frequent edge checks |
| Adjacency list | O(V + E) | O(degree(v)) | Sparse graphs and neighbor traversal |
| Edge list | O(E) | O(E) | Storing or sorting all edges |

**BFS** uses a queue to visit vertices level by level. Mark vertices when enqueued so each enters the queue once. **DFS** uses a stack (or recursion) to explore one path before backtracking. With adjacency lists, both take O(V + E) time and O(V) auxiliary space. For disconnected graphs, start a new traversal at every unvisited vertex.

## Java Examples

| File | Focus |
|---|---|
| [GraphAdjacencyList.java](GraphAdjacencyList.java) | Undirected adjacency-list construction |
| [GraphBFS.java](GraphBFS.java) | Queue-based breadth-first traversal |
| [GraphTraversal.java](GraphTraversal.java) | Iterative DFS and undirected cycle detection |\n| [0210-Course-Schedule-II](0210-Course-Schedule-II/README.md) | Directed topological sorting with Kahn's algorithm |

## Directed graphs and topological order\n\nA prerequisite relation is a directed edge from the required course to the course that depends on it. A topological ordering exists only for a directed acyclic graph (DAG). Kahn's algorithm repeatedly emits zero-indegree vertices; if fewer than V vertices are emitted, at least one directed cycle remains. The [Course Schedule II example](0210-Course-Schedule-II/README.md) implements this in O(V + E) time.\n\n## Learning Progression

1. Represent vertices and edges with an adjacency list
2. Build an undirected graph from an edge list
3. Trace BFS with a queue and mark vertices when enqueued
4. Trace iterative DFS with a stack
5. Detect a cycle in an undirected graph and visit every component\n6. Build a directed graph and compute a topological order with indegrees

## Interview Essentials

- For an undirected edge (u, v), insert both v in adj[u] and u in adj[v].
- Mark a vertex visited when enqueuing it in BFS so it enters the queue once.
- In undirected cycle detection, ignore only the edge back to the current vertex's parent.
- Run traversal from every unvisited vertex when the graph may be disconnected.
- With adjacency lists, BFS and DFS take O(V + E) time and O(V) auxiliary space.

## Learning Outcomes

Construct a graph, select a representation by density and operations, trace BFS/DFS, and explain the role of visited and parent state.

## Related Practice

Counts reflect files in this repository, not verified LeetCode acceptances. See the [validation report](../../docs/VALIDATION.md) for the verification scope.
