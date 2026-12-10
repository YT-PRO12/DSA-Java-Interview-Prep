/**
 * LeetCode 1448 — Count Good Nodes in Binary Tree.
 *
 * A node is good when its value is at least the maximum value on the path
 * from the root to that node. Carry that maximum during one DFS traversal.
 * Time: O(n). Auxiliary space: O(h) recursion stack.
 */
class Solution {
    public int goodNodes(TreeNode root) {
        return countGood(root, Integer.MIN_VALUE);
    }

    private int countGood(TreeNode node, int maximumOnPath) {
        if (node == null) {
            return 0;
        }

        int good = node.val >= maximumOnPath ? 1 : 0;
        int nextMaximum = Math.max(maximumOnPath, node.val);

        return good
                + countGood(node.left, nextMaximum)
                + countGood(node.right, nextMaximum);
    }
}
