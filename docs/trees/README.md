# Binary Tree and BST Interview Notes

A companion guide for the repository's [Binary Trees chapter](../../00-DSA-Roadmap/15-Binary-Trees/README.md) and [Binary Search Trees chapter](../../00-DSA-Roadmap/16-Binary-Search-Trees/README.md). These notes explain the reasoning behind the Java implementations; they are not a record of online submission status.

## Study sequence

| Order | Topic | Main idea |
|---:|---|---|
| 1 | [Recursion and DFS](01-recursion-and-dfs.md) | Define what one recursive call promises |
| 2 | [Level-order BFS](02-level-order-bfs.md) | Process one queue level at a time |
| 3 | [Height, balance and diameter](03-height-balance-and-diameter.md) | Reuse child results with postorder |
| 4 | [Build from traversals](04-build-from-traversals.md) | Turn traversal ranges into subtrees |
| 5 | [BST global bounds](05-bst-global-bounds.md) | Enforce every ancestor constraint |
| 6 | [BST inorder, rank and modes](06-bst-inorder-rank-and-modes.md) | Use sorted traversal order |
| 7 | [BST insertion and deletion](07-bst-insert-and-delete.md) | Preserve ordering while rewiring links |
| 8 | [Interview checklist](08-tree-interview-checklist.md) | Test edge cases and state complexity |

## Recommended repository problems

**Binary trees:** 94, 100, 101, 102, 104, 110, 144, 145, 226, and 543.

**Binary search trees:** 98, 108, 109, 230, 235, 450, 501, 530, 653, 669, 700, 701, 897, 938, and 1008.

Open the [Java solution index for binary trees](../../00-DSA-Roadmap/15-Binary-Trees/README.md) or the [BST solution index](../../00-DSA-Roadmap/16-Binary-Search-Trees/README.md) to move from a concept to its implementation.

## How to use these notes

For each problem, state the input contract, choose a traversal, define the helper's return value, and dry-run a small tree. Then explain time complexity, auxiliary stack or queue space, and output space separately. Compile one platform-style `Solution.java` at a time because many folders intentionally use the same class name.

The examples assume the usual interview convention that a tree is represented by nodes with `val`, `left`, and `right` fields. A problem's own statement takes precedence when its duplicate-value or input constraints differ.
