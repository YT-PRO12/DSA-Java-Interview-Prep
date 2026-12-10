import java.util.List;
class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode root = new TreeNode(3);
        TreeNode five = new TreeNode(5);
        root.left = five;
        root.right = new TreeNode(1);
        five.left = new TreeNode(6);
        five.right = new TreeNode(2);
        five.right.left = new TreeNode(7);
        five.right.right = new TreeNode(4);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);
        assert solution.distanceK(root, five, 2).equals(List.of(7, 4, 1));
        assert solution.distanceK(root, five, 0).equals(List.of(5));
        assert solution.distanceK(root, five, 3).equals(List.of(0, 8));
        assert solution.distanceK(root, five, 4).isEmpty();
        assert solution.distanceK(root, five, -1).isEmpty();
        assert solution.distanceK(root, new TreeNode(5), 1).isEmpty();
        assert solution.distanceK(null, five, 1).isEmpty();
    }
}
