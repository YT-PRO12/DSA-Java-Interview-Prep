public class RegressionTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution.validPath(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}, 0, 2),
                "vertices in one component must be connected");
        check(!solution.validPath(6, new int[][]{{0, 1}, {0, 2}, {3, 5}, {5, 4}, {4, 3}}, 0, 5),
                "separate components must remain disconnected");
        check(solution.validPath(1, new int[0][2], 0, 0),
                "a vertex is reachable from itself");
        check(!solution.validPath(2, new int[0][2], 0, 1),
                "isolated vertices are not connected");
        check(solution.validPath(4, new int[][]{{0, 1}, {0, 1}, {1, 2}}, 0, 2),
                "duplicate edges do not change connectivity");
        check(solution.validPath(4, new int[][]{{0, 1}, {2, 3}}, 2, 3),
                "union-find must preserve independent components");

        boolean invalid = false;
        try {
            solution.validPath(2, new int[][]{{0, 2}}, 0, 1);
        } catch (IllegalArgumentException expected) {
            invalid = true;
        }
        check(invalid, "out-of-range vertices must be rejected");
    }
}
