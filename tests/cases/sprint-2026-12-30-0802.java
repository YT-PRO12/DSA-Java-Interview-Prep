import java.util.List;

public class RegressionTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution.eventualSafeNodes(new int[][]{
            {1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}
        }).equals(List.of(2, 4, 5, 6)),
                "safe nodes must be returned in ascending order");
        check(solution.eventualSafeNodes(new int[][]{{1}, {2}, {0}}).isEmpty(),
                "a cycle has no eventual safe nodes");
        check(solution.eventualSafeNodes(new int[][]{{}, {0}, {3}, {}}).equals(List.of(0, 1, 2, 3)),
                "terminal nodes and paths ending at them are safe");
        check(solution.eventualSafeNodes(new int[0][0]).isEmpty(),
                "an empty graph has no safe nodes");
        boolean invalid = false;
        try {
            solution.eventualSafeNodes(new int[][]{{1}});
        } catch (IllegalArgumentException expected) {
            invalid = true;
        }
        check(invalid, "invalid neighbor IDs must be rejected");
    }
}
