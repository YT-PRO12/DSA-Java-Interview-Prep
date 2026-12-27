# DSA Learning Roadmap

[Repository guide](../README.md) · [Contribution guide](../CONTRIBUTING.md)

Follow the chapters in order, using each topic’s linked problem index, fundamentals, interview essentials, and learning outcomes. Recursion precedes backtracking and trees; graph fundamentals follow the BST chapter.

## Topic Index

| Order | Topic | LeetCode problems | Fundamentals | Java files |
|---:|---|---:|---:|---:|
| 01 | [Arrays](01-Arrays) | 6 | 6 | 12 |
| 02 | [Strings](02-Strings) | 9 | 7 | 16 |
| 03 | [Basic Math and Bit Manipulation](03-Basic-Math-and-Bit-Manipulation) | 3 | 3 | 6 |
| 04 | [Sorting](04-Sorting) | 2 | 3 | 5 |
| 05 | [Hashing and Prefix Sum](05-Hashing-and-Prefix-Sum) | 10 | 1 | 11 |
| 06 | [Two Pointers](06-Two-Pointers) | 6 | 2 | 8 |
| 07 | [Sliding Window](07-Sliding-Window) | 16 | 1 | 20 |
| 08 | [Binary Search](08-Binary-Search) | 18 | 0 | 20 |
| 09 | [Recursion](09-Recursion) | 2 | 3 | 5 |
| 10 | [Backtracking](10-Backtracking) | 13 | 0 | 13 |
| 11 | [Linked List](11-Linked-List) | 18 | 13 | 31 |
| 12 | [Stacks and Queues](12-Stacks-and-Queues) | 17 | 0 | 19 |
| 13 | [Greedy](13-Greedy) | 9 | 0 | 9 |
| 14 | [Heaps and Priority Queues](14-Heaps-and-Priority-Queues) | 7 | 1 | 8 |
| 15 | [Binary Trees](15-Binary-Trees) | 10 | 0 | 10 |
| 16 | [Binary Search Trees](16-Binary-Search-Trees) | 15 | 0 | 15 |
| 17 | [Graphs](17-Graphs) | 1 | 0 | 4 |
| | **Total** | **162** | **40** | **212** |

## Working Method

1. Understand the input/output contract and constraints.
2. Identify a pattern and state its invariant.
3. Implement in Java and explain complexity, including stack space.
4. Dry-run representative and boundary cases.
5. Compare with the existing implementation, then revisit without notes.

## Format and Scope

Official problem folders have a four-digit ID and the official title. Fundamentals have descriptive names under `Fundamentals/`. One canonical home per LeetCode ID keeps counts honest; other topics link to it.

The sorting chapter introduces iterative algorithms first. Revisit recursive merge/quick sort after Recursion. Generate Parentheses bridges Recursion and Backtracking, Sudoku provides constrained grid search, and Graphs introduces adjacency-list traversal, directed and undirected cycle detection, and topological sorting.

Standalone examples may use local node definitions or descriptive method names. Their algorithms can match a problem without being paste-ready submissions. The string-copy, character-return, and singly-linked flattening exercises are explicitly fundamentals because their contracts differ from the previously assigned LeetCode IDs.

This roadmap introduces graph fundamentals after Binary Search Trees. [Validation details](../docs/VALIDATION.md) distinguish compilation, runnable demos, regression suites, and online acceptance.
