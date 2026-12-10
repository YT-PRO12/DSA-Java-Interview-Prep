/**
 * LeetCode 617 — Merge Two Binary Trees.
 *
 * Merge overlapping nodes by summing values. When one side is null, reuse
 * the existing subtree from the other input instead of copying it.
 * The first tree is mutated where nodes overlap.
 * Time: O(min(n, m)) for visited overlapping nodes.
 * Auxiliary space: O(h) recursion stack; reused subtrees are not copied.
 */
class Solution {
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if (root1 == null) {
            return root2;
        }
        if (root2 == null) {
            return root1;
        }

        root1.val += root2.val;
        root1.left = mergeTrees(root1.left, root2.left);
        root1.right = mergeTrees(root1.right, root2.right);
        return root1;
    }
}
