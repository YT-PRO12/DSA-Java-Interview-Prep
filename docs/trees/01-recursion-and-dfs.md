# Recursion and depth-first traversal

A recursive tree solution becomes easier to reason about when the helper has one precise contract.

## Start with the empty subtree

For a node-based traversal, the null node is the base case. It represents an empty subtree; it is not an error.

A useful contract is: “Given the root of a subtree, return the requested result for every node in that subtree.” Then ask what the parent needs from its left and right children.

## Three DFS orders

For a node with left and right children:

| Traversal | Visit order | Common use |
|---|---|---|
| Preorder | Node, left, right | Copying or serializing a tree; root-first decisions |
| Inorder | Left, node, right | Sorted values in a BST |
| Postorder | Left, right, node | Height, balance, and bottom-up aggregation |

The recursive structure stays similar; the location of the “visit” operation changes.

## Example: inorder

    void inorder(TreeNode node, List<Integer> result) {
        if (node == null) return;
        inorder(node.left, result);
        result.add(node.val);
        inorder(node.right, result);
    }

The helper returns no value because its job is to append values into a shared result list. Its contract is different from a helper that returns subtree height or a boolean.

## Dry-run discipline

For a tree rooted at 2, with left child 1 and right child 3:

- Preorder: 2, 1, 3
- Inorder: 1, 2, 3
- Postorder: 1, 3, 2

Trace the left call completely before returning to the parent. This makes the call stack and traversal order visible.

## Complexity

A traversal visits each node once: O(n) time.

Recursive auxiliary stack space is O(h), where h is the tree height. A balanced tree has height O(log n), while a completely skewed tree can have height O(n). If the algorithm also returns a list of all node values, that output itself requires O(n) space and should be reported separately.

## Common mistakes

- Forgetting the null base case.
- Visiting the node in the wrong place for the requested traversal.
- Confusing a helper that mutates a result list with one that returns a computed subtree value.
- Claiming O(log n) stack space without stating a balance assumption.
- Keeping mutable instance fields between calls without resetting them.

Continue with [level-order BFS](02-level-order-bfs.md) or [height, balance and diameter](03-height-balance-and-diameter.md).
