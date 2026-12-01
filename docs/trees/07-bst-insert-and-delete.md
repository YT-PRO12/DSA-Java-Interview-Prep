# BST insertion and deletion

A BST operation must preserve the ordering invariant after every pointer change.

## Search and insertion

Compare the target with the current node:

- Smaller: continue into the left subtree.
- Larger: continue into the right subtree.
- Equal: follow the problem's duplicate policy.

For recursive insertion, return the updated subtree root from each call and assign it back to the parent's child link. The public method returns the root, because inserting into an empty tree creates a new root.

Search and insertion take O(h) time and O(h) stack space in recursive form. An iterative implementation can use O(1) auxiliary space. Here h is the tree height, not automatically log n.

## Deletion cases

Find the node first. Then handle its structure:

1. **No children:** replace it with null.
2. **One child:** replace it with the existing child.
3. **Two children:** choose the inorder successor (the smallest node in the right subtree) or the inorder predecessor (the largest node in the left subtree), copy its value, then delete that replacement node from its original position.

The successor has no left child, so removing it requires at most a right-child link replacement. The same ordering invariant remains valid after the operation.

## Preserve returned roots

A recursive delete helper should return the root of the updated subtree. Assign that return value to node.left or node.right, and return the possibly changed node. The top-level method must return the resulting root; otherwise deleting the original root can be lost.

## Complexity

Search, insertion, and deletion are O(h). A balanced tree often has h = O(log n), but a skewed BST has h = O(n). Do not claim guaranteed logarithmic behavior unless the tree is self-balancing or the input constraints guarantee balance.

## Dry-run checklist

- Delete a missing key.
- Delete a leaf.
- Delete a node with only a left child.
- Delete a node with only a right child.
- Delete a node with two children.
- Delete the root in each structural case.
- Search or insert in an empty tree.
- Recheck inorder ordering after each operation.

See the [global-bounds validation notes](05-bst-global-bounds.md) and the [interview checklist](08-tree-interview-checklist.md).
