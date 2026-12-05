import java.util.Arrays;

class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        assert Arrays.deepEquals(
                solution.merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}}),
                new int[][]{{1, 6}, {8, 10}, {15, 18}});
        assert Arrays.deepEquals(
                solution.merge(new int[][]{{1, 4}, {4, 5}}),
                new int[][]{{1, 5}});
        assert Arrays.deepEquals(
                solution.merge(new int[][]{{5, 7}, {1, 10}, {2, 3}}),
                new int[][]{{1, 10}});
        assert Arrays.deepEquals(
                solution.merge(new int[][]{{-8, -4}, {-3, -1}}),
                new int[][]{{-8, -4}, {-3, -1}});
        assert Arrays.deepEquals(
                solution.merge(new int[][]{{2, 3}}),
                new int[][]{{2, 3}});
        assert solution.merge(new int[0][0]).length == 0;
    }
}
