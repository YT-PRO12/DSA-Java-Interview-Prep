class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        assert solution.coinChange(new int[]{1, 2, 5}, 11) == 3;
        assert solution.coinChange(new int[]{2}, 3) == -1;
        assert solution.coinChange(new int[]{1}, 0) == 0;
        assert solution.coinChange(new int[]{2, 3, 5}, 11) == 3;
        assert solution.coinChange(new int[]{1, 3, 4, 5}, 7) == 2;
        assert solution.coinChange(new int[0], 4) == -1;
        assert solution.coinChange(new int[]{1}, -1) == -1;
    }
}
