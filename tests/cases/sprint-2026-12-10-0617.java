class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode first = new TreeNode(1);
        first.left = new TreeNode(3);
        first.right = new TreeNode(2);
        first.left.left = new TreeNode(5);
        TreeNode second = new TreeNode(2);
        second.left = new TreeNode(1);
        second.right = new TreeNode(3);
        second.left.right = new TreeNode(4);
        second.right.right = new TreeNode(7);
        TreeNode merged = solution.mergeTrees(first, second);
        assert merged == first;
        assert merged.val == 3;
        assert merged.left.val == 4;
        assert merged.left.left.val == 5;
        assert merged.left.right.val == 4;
        assert merged.right.val == 5;
        assert merged.right.right.val == 7;
        TreeNode onlySecond = new TreeNode(8);
        assert solution.mergeTrees(null, onlySecond) == onlySecond;
        TreeNode onlyFirst = new TreeNode(9);
        assert solution.mergeTrees(onlyFirst, null) == onlyFirst;
        assert solution.mergeTrees(null, null) == null;
    }
}
