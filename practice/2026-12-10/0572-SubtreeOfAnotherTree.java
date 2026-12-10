/**
 * LeetCode 572 — Subtree of Another Tree.
 *
 * Try each node in the root tree as a possible matching root. The structural
 * comparison checks both value and shape, including null-child positions.
 * Time: O(n * m) worst case, where n and m are the tree sizes.
 * Auxiliary space: O(h1 + h2) for recursive call stacks.
 */
class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (subRoot == null) {
            return true;
        }
        if (root == null) {
            return false;
        }

        return sameTree(root, subRoot)
                || isSubtree(root.left, subRoot)
                || isSubtree(root.right, subRoot);
    }

    private boolean sameTree(TreeNode first, TreeNode second) {
        if (first == null || second == null) {
            return first == second;
        }

        return first.val == second.val
                && sameTree(first.left, second.left)
                && sameTree(first.right, second.right);
    }
}
