# Level-order traversal with BFS

Breadth-first search visits a tree one depth level at a time. A FIFO queue is the natural data structure: nodes discovered first are processed first.

## Queue invariant

At the start of each outer-loop iteration, the queue contains the nodes waiting at the current level, in left-to-right order. Capture the queue size before processing that level. Newly enqueued children belong to the next level and must not extend the current level's loop.

## Java pattern

    List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(level);
        }
        return result;
    }

## Example

For a tree with root 1, children 2 and 3, and grandchildren 4 and 5 under node 2, the result is:

    [
      [1],
      [2, 3],
      [4, 5]
    ]

When node 1 is removed, its children enter the queue. The saved level size is 1, so node 2 is not accidentally consumed in the same iteration as node 1.

## Complexity

Every node is enqueued and removed once: O(n) time.

The queue uses O(w) auxiliary space, where w is the maximum number of nodes at any one level. The returned nested list stores O(n) output values; report that separately from the working queue.

## Common mistakes

- Using the changing queue size as the loop condition instead of saving it.
- Adding null children to an ArrayDeque, which does not allow null elements.
- Returning one flat list when the contract requires a list per level.
- Forgetting the empty-root case.
- Assuming queue space is always O(log n); a wide complete tree can have O(n) nodes on its last level.

Compare this queue-based traversal with [recursive DFS](01-recursion-and-dfs.md) and the tree's [height and diameter](03-height-balance-and-diameter.md).
