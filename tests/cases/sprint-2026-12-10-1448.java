class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.left.left = new TreeNode(3);
        root.right.left = new TreeNode(1);
        root.right.right = new TreeNode(5);
        assert solution.goodNodes(root) == 4;
        TreeNode negative = new TreeNode(-1);
        negative.left = new TreeNode(-2);
        negative.right = new TreeNode(-1);
        assert solution.goodNodes(negative) == 2;
        assert solution.goodNodes(new TreeNode(Integer.MIN_VALUE)) == 1;
        assert solution.goodNodes(null) == 0;
    }
}
