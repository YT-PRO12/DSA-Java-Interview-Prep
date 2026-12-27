# Java Verification

From the repository root:

```bash
python scripts/verify_java.py
```

Requires Python 3.10+ and JDK 17+. Set `JAVA_HOME` or put `javac` and `java` on PATH. Each roadmap source is copied into a temporary directory and compiled alone, avoiding collisions among classes named `Solution` and among preserved demo variants. Temporary classes are automatically removed.

- All roadmap Java files are compiled.
- Sources registered in [cases.json](cases.json) run their Java assertion harness.
- Any source with `public static void main` also runs as a smoke test; successful execution alone does not prove correctness.
- [TreeNode.java](support/TreeNode.java) and [ListNode.java](support/ListNode.java) are local equivalents of platform-provided types, used only when needed.

Run the newly prepared examples only with `python scripts/verify_java.py --new-only`. Use `--jobs 2` to reduce simultaneous compiler processes.

Regression coverage spans arithmetic boundaries, bit positions, sorting, prefix sums, pointer partitions, recursion, combinatorial invariants, interval and scheduling oracles, heap order, and graph/DP patterns. The current suite inventory is maintained in [cases.json](cases.json).

These tests do not submit to LeetCode or establish online acceptance. Existing algorithms are preserved; their compilation and demo checks are not exhaustive regression coverage. Stateful preserved tree examples should be instantiated afresh for each independent invocation.


## Regression test design standards

- Cover normal behavior and important boundaries: empty and singleton inputs, duplicate values, and lower/upper insertion positions where applicable.
- Keep assertions deterministic and independent of console output.
- Keep each harness isolated to its matching source; avoid shared mutable state.
- Preserve the original LeetCode method signature and put assertions in `tests/cases/`.
- Register new cases in `cases.json` with repository-relative paths.

GitHub Actions runs repository validation and Java compilation/regression checks on pushes and pull requests.

## Array and string regression coverage

The registered suite now includes boundary checks for ten foundational/interview problems:

- Rotate Image: singleton, 2×2, and standard 3×3 clockwise rotations.
- Maximum Subarray: mixed-sign, all-negative, singleton, and zero arrays.
- Set Matrix Zeroes: interior markers and first-row/first-column behavior.
- Majority Element: repeated candidates and small valid inputs.
- Longest Palindromic Substring: odd/even lengths, singleton and empty strings.
- String to Integer (atoi): whitespace, signs, trailing text, and integer overflow clamping.
- Two Sum: duplicate values, negative values, and no-solution behavior.
- Product of Array Except Self: one zero, multiple zeros, and singleton input.
- Container With Most Water and Trapping Rain Water: known examples and monotone/flat boundaries.

Run `python scripts/verify_java.py` to compile each source in isolation and execute the registered regression assertions. Report the CI result from the actual workflow, not from the presence of a test file alone.

## Additional array, string, and hash-pattern coverage

The regression registry includes focused suites for:

- Majority Element II and Max Consecutive Ones: frequency thresholds, duplicates, empty inputs, and run boundaries.
- Longest Common Prefix: no common prefix, empty input, and identical strings.
- Add Strings and Multiply Strings: carry chains, zero products, and values beyond primitive integer width.
- Group Anagrams and Longest Consecutive Sequence: grouping stability, empty strings, duplicates, and negative sequences.
- Subarray Sum Equals K: repeated prefix sums, negative values, and empty input.
- 3Sum and Longest Substring Without Repeating Characters: duplicate elimination, no-solution cases, repeated characters, and empty strings.

Run `python scripts/validate_repository.py` and `python scripts/verify_java.py` before opening a PR. Counts in `tests/cases.json` represent registered local regression suites, not accepted LeetCode submissions.

## December 5, 2026 practice coverage

The latest date-stamped batch adds seven standalone Java solutions and registered regression harnesses:

- Merge Intervals: nested, touching, disjoint, negative, singleton, and empty inputs.
- Word Break: valid and invalid segmentations, overlapping dictionary words, and empty input.
- Number of Islands: connected components, diagonal separation, all-water, and empty grids.
- Course Schedule: valid dependency chains, cycles, self-dependencies, and repeated edges.
- Longest Increasing Subsequence: increasing, decreasing, duplicate, and empty arrays.
- Coin Change: reachable and unreachable amounts, zero amount, and empty coin sets.
- Longest Common Subsequence: matching, disjoint, repeated-character, and empty-string inputs.

Open the [December 5 practice index](../practice/2026-12-05/README.md) for the algorithm invariants and complexity analysis. Use `python scripts/verify_java.py --new-only` to run the registered practice cases.


## Graph fundamentals regression coverage — 25 December 2026

The Graphs chapter is registered in the same isolated compile-and-run harness as
other Java examples:

- Adjacency list: symmetric undirected edges, insertion order, immutable
  neighbor views, invalid vertices, and non-mutating failed insertion.
- BFS: level order, duplicate neighbor entries, disconnected components,
  invalid start vertices, and malformed adjacency entries.
- DFS and cycle detection: deterministic iterative order, acyclic graphs,
  cycles in later components, self-loops, and malformed inputs.

Run `python scripts/verify_java.py --new-only` to execute all registered
regression harnesses, including these three graph tests.


## Directed graph regression coverage — 26 December 2026

Course Schedule II now has an isolated compile-and-run harness covering
dependency chains, branching DAGs, duplicate edges, directed cycles,
self-dependencies, zero courses, and malformed prerequisite inputs. The harness
checks ordering constraints instead of relying on one arbitrary valid order.


## Directed cycle-detection regression coverage — 27 December 2026

The GraphTraversal harness now checks iterative three-state DFS on acyclic
cross-edge graphs, back edges, disconnected cycles, self-loops, empty graphs,
and malformed adjacency input. The color states distinguish an edge to an
active ancestor (a cycle) from an edge to a vertex already fully processed.
