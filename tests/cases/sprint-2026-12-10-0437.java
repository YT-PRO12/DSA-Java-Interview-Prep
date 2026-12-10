class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(5);
        root.right = new TreeNode(-3);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(2);
        root.right.right = new TreeNode(11);
        root.left.left.left = new TreeNode(3);
        root.left.left.right = new TreeNode(-2);
        root.left.right.right = new TreeNode(1);
        assert solution.pathSum(root, 8) == 3;
        TreeNode repeatedPrefix = new TreeNode(1);
        repeatedPrefix.left = new TreeNode(-1);
        assert solution.pathSum(repeatedPrefix, 0) == 1;
        assert solution.pathSum(repeatedPrefix, 0) == 1;
        TreeNode negatives = new TreeNode(-2);
        negatives.left = new TreeNode(-3);
        assert solution.pathSum(negatives, -5) == 1;
        assert solution.pathSum(new TreeNode(5), 5) == 1;
        assert solution.pathSum(null, 0) == 0;
    }
}
