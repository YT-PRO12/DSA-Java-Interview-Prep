class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        assert solution.lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}) == 4;
        assert solution.lengthOfLIS(new int[]{0, 1, 0, 3, 2, 3}) == 4;
        assert solution.lengthOfLIS(new int[]{7, 7, 7, 7}) == 1;
        assert solution.lengthOfLIS(new int[]{5, 4, 3, 2, 1}) == 1;
        assert solution.lengthOfLIS(new int[]{1, 2, 3, 4, 5}) == 5;
        assert solution.lengthOfLIS(new int[0]) == 0;
    }
}
