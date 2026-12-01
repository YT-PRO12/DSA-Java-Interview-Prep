# Validate a BST with global bounds

A binary search tree is defined by an ordering rule over entire subtrees, not merely each parent-child pair.

Under the strict ordering convention used by the repository's Validate Binary Search Tree solution:

- Every value in the left subtree is smaller than the node.
- Every value in the right subtree is larger than the node.
- The rule must hold recursively for all descendants.

## Why checking only children is incorrect

Consider this shape:

    10
       \
        15
       /
      6

The value 6 is smaller than its parent 15, but it is in the right subtree of 10. It violates the ancestor constraint and the whole tree is invalid.

## Pass the permitted interval

Start with the full integer range. At a node, require:

    low < node.val < high

Then recurse:

- Left child gets (low, node.val).
- Right child gets (node.val, high).

The lower and upper bounds carry every ancestor decision into the current subtree.

## Avoid integer-boundary overflow

If node values are Java ints, use long bounds initialized with Long.MIN_VALUE and Long.MAX_VALUE. This permits valid values equal to Integer.MIN_VALUE or Integer.MAX_VALUE without special-case arithmetic.

For strict BSTs, use <= and >= as rejection conditions. If a problem allows duplicates, its stated placement rule must be modeled explicitly; do not silently change strict inequalities.

## Complexity

Each node is visited once: O(n) time. Recursive stack space is O(h), which can become O(n) for a skewed tree.

## Interview checks

- Test a value that violates a distant ancestor bound.
- Test Integer.MIN_VALUE and Integer.MAX_VALUE.
- Test a duplicate value under the problem's exact duplicate policy.
- Explain why local parent-child comparisons are insufficient.
- State the range convention and whether endpoints are inclusive.

Continue with [BST inorder, rank, and modes](06-bst-inorder-rank-and-modes.md).
