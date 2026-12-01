# Binary tree and BST interview checklist

Use this checklist after deriving a solution and before explaining it aloud.

## Clarify the contract

- Is the input empty, and what should the result be?
- Are duplicate node values allowed? If so, where may equal values appear?
- Is height measured in nodes or edges?
- Is the diameter measured in nodes or edges?
- Does the problem guarantee a valid k, sorted input, unique traversal values, or a non-null target?
- Should the input tree be modified or preserved?

## Choose the traversal

| Need | Likely approach |
|---|---|
| Visit each node in a chosen order | DFS |
| Process nodes by depth | BFS with a queue |
| Compute a parent result from both children | Postorder |
| Read BST values in sorted order | Inorder |
| Validate every ancestor constraint | BST lower/upper bounds |
| Reconstruct from preorder and inorder | Index map plus recursive ranges |

## Test edge cases

- Empty tree and one-node tree.
- Left-skewed and right-skewed trees.
- Complete or wide trees.
- A target at the root, a leaf, an internal node, or absent.
- Duplicate values if allowed.
- Integer minimum and maximum values.
- k at its smallest and largest valid values.
- Two consecutive calls on the same Solution instance when mutable fields are used.

## Explain complexity precisely

Let n be the number of nodes, h the tree height, and w the maximum level width.

- A full traversal is usually O(n) time.
- Recursive DFS uses O(h) call-stack space.
- Iterative DFS commonly uses O(h) stack space.
- BFS uses O(w) queue space.
- A returned list of node values uses O(n) output space.
- BST search, insert, and delete take O(h), not guaranteed O(log n) for an ordinary unbalanced BST.

State whether output storage is excluded from auxiliary-space complexity.

## Explain correctness

A strong interview explanation states:

1. The invariant or helper contract.
2. Why the base case matches the empty subtree.
3. Why each recursive call gets the correct child or interval.
4. Why each node is processed no more than the intended number of times.
5. Why the returned answer includes all valid candidates.

## Repository study path

Work through the [Binary Trees chapter](../../00-DSA-Roadmap/15-Binary-Trees/README.md), then the [BST chapter](../../00-DSA-Roadmap/16-Binary-Search-Trees/README.md). Finish by compiling the relevant isolated Java solution and running its registered regression case with the repository verification script.
