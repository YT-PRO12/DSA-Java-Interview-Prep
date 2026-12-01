# Building a tree from preorder and inorder

Preorder and inorder together determine a binary tree when all node values are unique.

- Preorder visits root, left subtree, right subtree.
- Inorder visits left subtree, root, right subtree.

The first value in a preorder range is therefore the root of that subtree. Its position in inorder tells how many values belong to the left subtree.

## Example

Preorder: 3, 9, 20, 15, 7

Inorder: 9, 3, 15, 20, 7

The first preorder value, 3, is the root. In inorder, 9 lies to its left, while 20, 15, and 7 lie to its right. The left subtree has one node; the remaining four preorder values are split accordingly for the next recursive calls.

## Efficient construction

1. Build a map from each value to its index in inorder.
2. Keep a preorder cursor that advances exactly once per node.
3. For an inorder interval [left, right], the next preorder value becomes the root.
4. Recursively construct the left interval, then the right interval.

With a hash map, construction takes O(n) expected time and O(n) auxiliary space for the map, recursion, and created nodes. The result tree itself contains n nodes.

## State management

A common implementation stores the preorder cursor in a static or instance field. That is safe only when the state is reset for every public call. Otherwise, reusing the same Solution object can start the next construction at the wrong index.

Prefer a local cursor or a helper that receives the cursor explicitly. Also validate the problem's assumptions: duplicate values make the simple value-to-index map ambiguous, and mismatched traversal contents cannot describe the same tree.

## Boundary checks

- Both traversals empty should return null.
- A single value should produce one node.
- A left-only or right-only tree should preserve the correct shape.
- Preorder and inorder lengths and value sets must agree when validation is part of the contract.
- Do not use a static cursor that leaks between calls.

This reconstruction pattern differs from [BST preorder construction](../../00-DSA-Roadmap/16-Binary-Search-Trees/1008-Construct-Binary-Search-Tree-from-Preorder-Traversal/Solution.java), which uses the BST ordering invariant rather than an inorder index map.
