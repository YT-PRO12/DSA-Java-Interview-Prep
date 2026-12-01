# BST inorder, rank, minimum difference, and modes

The inorder traversal of a BST visits values in nondecreasing order. Under a strict BST convention, the sequence is strictly increasing. This turns several tree questions into ordered-stream problems.

## Kth smallest value

Iterative inorder traversal uses a stack to pause while exploring the left side:

1. Push the current node and keep moving left.
2. Pop the next node; this is the next smallest value.
3. Decrement k. When k reaches zero, return the popped value.
4. Move to the popped node's right child and repeat.

The traversal can stop early. Its time is O(h + k) for a tree where it reaches the kth node, with O(h) stack space. A full traversal is O(n).

Validate the constraints on k if the public method owns input validation. The online problem may guarantee a valid k, but a reusable utility may not.

## Minimum absolute difference

Because inorder values are ordered, the minimum difference between any two distinct BST values occurs between adjacent values in that order.

Keep the previous visited value and update the minimum using the current value minus the previous one. Use a sufficiently wide type for subtraction if the constraints can span the full Java int range.

## Mode values

The mode is the most frequent value. In a BST, inorder traversal groups equal values together when duplicates are permitted. Track the current run length and the maximum run length; clear or append to the result when the run grows or ties the maximum.

If the problem assumes unique values, every frequency is one. Follow the actual problem's duplicate-value constraints rather than assuming all BST variants use the same rule.

## Mutable state and object reuse

Recursive solutions often store fields such as previous node/value, current count, maximum count, or the answer list. Reset every field at the start of the public method, or move state into a local helper object. Otherwise a second call on the same Solution instance may inherit the first call's values.

## Complexity

A full inorder pass is O(n) time and O(h) stack space. If the algorithm stops after k visits, it may do less work. The output list for modes can contain O(n) values in the worst case.

Next: [BST insertion and deletion](07-bst-insert-and-delete.md).
