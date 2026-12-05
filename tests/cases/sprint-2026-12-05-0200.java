class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        assert solution.numIslands(grid(
                "11110",
                "11010",
                "11000",
                "00000")) == 1;
        assert solution.numIslands(grid(
                "11000",
                "11000",
                "00100",
                "00011")) == 3;
        assert solution.numIslands(grid("000", "000")) == 0;
        assert solution.numIslands(grid("1")) == 1;
        assert solution.numIslands(grid("10", "01")) == 2;
        assert solution.numIslands(new char[0][0]) == 0;
    }

    private static char[][] grid(String... rows) {
        char[][] result = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) {
            result[i] = rows[i].toCharArray();
        }
        return result;
    }
}
