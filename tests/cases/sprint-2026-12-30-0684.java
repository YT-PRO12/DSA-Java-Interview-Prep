import java.util.Arrays;

public class RegressionTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        check(Arrays.equals(solution.findRedundantConnection(new int[][]{{1, 2}, {1, 3}, {2, 3}}),
                new int[]{2, 3}), "the last edge closing the cycle is redundant");
        check(Arrays.equals(solution.findRedundantConnection(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}),
                new int[]{1, 4}), "a longer cycle must be detected");
        check(Arrays.equals(solution.findRedundantConnection(new int[][]{{1, 1}}),
                new int[]{1, 1}), "a self-loop closes a cycle");
        check(solution.findRedundantConnection(new int[0][2]).length == 0,
                "an empty edge list has no redundant edge");
        boolean invalid = false;
        try {
            solution.findRedundantConnection(new int[][]{{0, 1}});
        } catch (IllegalArgumentException expected) {
            invalid = true;
        }
        check(invalid, "non-positive labels must be rejected");
    }
}
