# Graphs

[Roadmap](../README.md) · [Repository guide](../../README.md)

A graph models relationships. It consists of a set of vertices (V) and a set
of edges (E): (G=(V,E)). Vertices are the entities; edges describe which
entities are connected.

## 1. Vocabulary

- **Undirected graph:** an edge between (u) and (v) can be traversed both ways.
- **Directed graph:** an edge (u \to v) has a direction.
- **Weighted graph:** every edge has an associated cost or weight.
- **Degree:** the number of incident edges; directed graphs distinguish
  in-degree and out-degree.
- **Path:** a sequence of connected vertices.
- **Cycle:** a path that returns to its starting vertex without repeating
  internal vertices.

This chapter uses simple, unweighted, undirected graphs unless a method says
otherwise.

## 2. Adjacency-list representation

An adjacency list stores the neighbors of each vertex. For example:

```text
0 -- 1
|    |
2 -- 3

0: [1, 2]
1: [0, 3]
2: [0, 3]
3: [1, 2]
```

For an undirected edge ((u,v)), insert (v) in (u)'s list and (u) in
(v)'s list. With an adjacency list, storage is (O(V+E)), and iterating
through all neighbors across the graph takes (O(V+E)).

| Representation | Space | Check if edge exists |
| --- | ---: | ---: |
| Adjacency matrix | (O(V^2)) | (O(1)) |
| Adjacency list | (O(V+E)) | (O(\deg(v))) |
| Edge list | (O(E)) | (O(E)) |

Use an adjacency list for sparse graphs and when algorithms repeatedly visit
neighbors.

## 3. Traversal

**Breadth-first search (BFS)** explores a graph level by level with a queue.
Mark a vertex as visited when it is enqueued—not when it is removed—so the
same vertex cannot enter the queue several times. BFS finds shortest paths in
an unweighted graph when storing parent/distance information.

**Depth-first search (DFS)** follows one path as far as possible before
backtracking. It can be implemented with recursion or an explicit stack.
DFS is useful for reachability, connected components, and cycle-related tasks.

Both traversals take (O(V+E)) time with an adjacency list and (O(V))
auxiliary space.

## 4. Java examples

- [GraphAdjacencyList.java](GraphAdjacencyList.java) — build an undirected graph.
- [GraphBFS.java](GraphBFS.java) — visit vertices level by level.
- [GraphTraversal.java](GraphTraversal.java) — iterative DFS and undirected
  cycle detection.

Compile one example at a time from this directory:

```bash
javac GraphAdjacencyList.java
java GraphAdjacencyList

javac GraphBFS.java
java GraphBFS

javac GraphTraversal.java
java GraphTraversal
```

## 5. Interview checklist

1. Confirm whether vertices are numbered from (0) or (1).
2. Confirm whether the graph is directed, weighted, connected, or may contain
   duplicate edges or self-loops.
3. Build the adjacency list without confusing vertex count with edge count.
4. Use a visited array/set to prevent revisiting vertices.
5. For disconnected graphs, start a traversal from every unvisited vertex.
6. State the (O(V+E)) time and (O(V)) auxiliary space bounds.

Weighted shortest paths, topological sorting, disjoint-set union, and advanced
graph algorithms are follow-up topics after these fundamentals.
