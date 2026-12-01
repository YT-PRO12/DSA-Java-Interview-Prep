# Height, balance, and diameter

These problems are good examples of why postorder traversal is useful: a parent often needs information computed by both child subtrees.

## Height contract

Use one consistent definition. In the repository's tree problems, a common convention is height measured in nodes:

- Empty subtree: height 0.
- Leaf node: height 1.
- Otherwise: 1 + max(left height, right height).

Do not switch between node-count and edge-count conventions midway through a solution.

## Balanced binary tree

A node is height-balanced when the heights of its left and right subtrees differ by at most one, and both subtrees are themselves balanced.

A simple but inefficient implementation recomputes subtree height at every node. In a skewed tree, those repeated scans can take O(n²) time.

A better postorder helper returns the subtree height when balanced and a sentinel such as -1 when unbalanced:

    int heightOrFailure(TreeNode node) {
        if (node == null) return 0;

        int left = heightOrFailure(node.left);
        if (left == -1) return -1;

        int right = heightOrFailure(node.right);
        if (right == -1) return -1;

        if (Math.abs(left - right) > 1) return -1;
        return 1 + Math.max(left, right);
    }

The public method checks whether the helper result is not -1. The sentinel carries both pieces of information: a valid height or early failure.

## Diameter of a binary tree

The diameter is the number of edges on the longest path between any two nodes. The longest path may pass through a node even when that node is not the root.

At each node, a path passing through that node has:

    leftHeight + rightHeight

edges, because the child heights are measured in nodes. Update a shared maximum with this candidate, then return the node's height to the parent.

This separates two quantities:

- The helper returns height in nodes.
- The candidate updates diameter in edges.

For a single-node tree, height is 1 and diameter is 0.

## Complexity

The optimized balance and diameter traversals visit each node a constant number of times: O(n) time and O(h) recursive stack space. A skewed tree can still make the call stack O(n).

## Interview checks

- State whether height is measured in nodes or edges.
- State the diameter's unit explicitly.
- Test an empty tree and a single-node tree.
- Test a skewed tree and a tree whose longest path does not pass through the root.
- Explain why the optimized helper does not recompute a child's height.

Next: [building a tree from traversals](04-build-from-traversals.md).
