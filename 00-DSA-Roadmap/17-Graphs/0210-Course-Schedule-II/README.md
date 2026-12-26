# 0210. Course Schedule II

**Pattern:** Directed graph · Topological sorting · Kahn's algorithm

## Problem

Return one valid order in which all courses can be completed. A pair
`[course, prerequisite]` means the prerequisite must appear first. Return an
empty array when the dependency graph contains a cycle.

## Approach

1. Create a directed edge from each prerequisite to the course that depends on it.
2. Count incoming edges with an `indegree` array.
3. Add every zero-indegree course to a FIFO queue.
4. Remove one ready course, append it to the answer, and reduce the indegree of
   each dependent course.
5. Enqueue a dependent course exactly when its indegree reaches zero.
6. If all courses were emitted, return the order; otherwise a cycle prevented a
   complete topological ordering, so return an empty array.

Duplicate prerequisite pairs are counted and consumed symmetrically. Independent
courses and disconnected graph components are handled by the initial queue.

## Complexity

- **Time:** O(V + E), because each course is enqueued once and each prerequisite
  edge is processed once.
- **Space:** O(V + E) for the adjacency list, indegrees, queue, and output array.

Here V is the number of courses and E is the number of prerequisite pairs.

## Important cases

- A dependency chain has one valid ordering.
- Multiple independent courses can appear in any valid topological order.
- Duplicate edges must increment and decrement indegree the same number of times.
- A directed cycle, including a self-dependency, makes a complete ordering
  impossible.
- Zero courses produce an empty valid ordering.
