class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        assert solution.canFinish(2, new int[][]{{1, 0}});
        assert !solution.canFinish(2, new int[][]{{1, 0}, {0, 1}});
        assert solution.canFinish(4, new int[0][2]);
        assert !solution.canFinish(1, new int[][]{{0, 0}});
        assert solution.canFinish(3, new int[][]{{1, 0}, {1, 0}, {2, 1}});
        assert solution.canFinish(3, new int[][]{{1, 0}, {2, 0}});
    }
}
