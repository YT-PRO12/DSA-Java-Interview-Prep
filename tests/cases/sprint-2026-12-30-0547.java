public class RegressionTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution.findCircleNum(new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}) == 2,
                "connected cities must form one province");
        check(solution.findCircleNum(new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}) == 3,
                "isolated cities are separate provinces");
        check(solution.findCircleNum(new int[][]{{1, 1}, {1, 1}}) == 1,
                "a fully connected group is one province");
        check(solution.findCircleNum(new int[0][0]) == 0,
                "an empty matrix contains no provinces");
        check(solution.findCircleNum(new int[][]{{1}}) == 1,
                "a single city forms one province");
        boolean invalid = false;
        try {
            solution.findCircleNum(new int[][]{{1, 0}, {0}});
        } catch (IllegalArgumentException expected) {
            invalid = true;
        }
        check(invalid, "ragged matrices must be rejected");
    }
}
