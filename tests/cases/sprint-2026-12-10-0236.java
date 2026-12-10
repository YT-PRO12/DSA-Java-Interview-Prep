class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();

        TreeNode root = new TreeNode(3);
        TreeNode five = new TreeNode(5);
        TreeNode one = new TreeNode(1);
        TreeNode four = new TreeNode(4);
        root.left = five;
        root.right = one;
        five.left = new TreeNode(6);
        five.right = new TreeNode(2);
        five.right.left = four;
        five.right.right = new TreeNode(7);
        one.left = new TreeNode(0);
        one.right = new TreeNode(8);

        assert solution.lowestCommonAncestor(root, five, one) == root;
        assert solution.lowestCommonAncestor(root, five, four) == five;
        assert solution.lowestCommonAncestor(root, four, four) == four;
        assert solution.lowestCommonAncestor(null, five, one) == null;
    }
}
