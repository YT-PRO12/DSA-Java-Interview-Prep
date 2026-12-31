public class RegressionTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution.findTheCity(4, new int[][]{
                {0, 1, 3}, {1, 2, 1}, {2, 3, 1}, {0, 3, 10}
        }, 2) == 0, "only the chain's middle cities have reachable neighbors");

        check(solution.findTheCity(4, new int[0][3], 100) == 3,
                "disconnected cities tie at zero and greatest index wins");

        check(solution.findTheCity(2, new int[][]{
                {0, 1, 10}, {0, 1, 3}
        }, 3) == 1, "parallel edges retain the minimum weight and resolve ties");

        check(solution.findTheCity(3, new int[][]{
                {0, 1, 2}, {1, 2, 2}, {0, 2, 9}
        }, 4) == 2, "shortest paths may improve a direct edge");

        check(solution.findTheCity(1, new int[0][3], 0) == 0,
                "a single vertex has no other reachable cities");

        boolean invalidEndpoint = false;
        try {
            solution.findTheCity(2, new int[][]{{0, 2, 1}}, 1);
        } catch (IllegalArgumentException expected) {
            invalidEndpoint = true;
        }
        check(invalidEndpoint, "out-of-range endpoints must be rejected");

        boolean invalidWeight = false;
        try {
            solution.findTheCity(2, new int[][]{{0, 1, 0}}, 1);
        } catch (IllegalArgumentException expected) {
            invalidWeight = true;
        }
        check(invalidWeight, "non-positive edge weights must be rejected");
    }
}
