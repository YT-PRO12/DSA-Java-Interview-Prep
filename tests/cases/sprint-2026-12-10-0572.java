class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(4);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(2);
        TreeNode candidate = new TreeNode(4);
        candidate.left = new TreeNode(1);
        candidate.right = new TreeNode(2);
        assert solution.isSubtree(root, candidate);
        candidate.right.left = new TreeNode(0);
        assert !solution.isSubtree(root, candidate);
        assert solution.isSubtree(root, null);
        assert !solution.isSubtree(null, new TreeNode(1));
        assert solution.isSubtree(null, null);
    }
}
