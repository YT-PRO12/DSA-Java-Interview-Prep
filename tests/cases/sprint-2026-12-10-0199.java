import java.util.List;

class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(4);
        assert solution.rightSideView(root).equals(List.of(1, 3, 4));

        TreeNode leftHeavy = new TreeNode(1);
        leftHeavy.left = new TreeNode(2);
        leftHeavy.left.left = new TreeNode(3);
        assert solution.rightSideView(leftHeavy).equals(List.of(1, 2, 3));

        assert solution.rightSideView(new TreeNode(9)).equals(List.of(9));
        assert solution.rightSideView(null).isEmpty();
    }
}
