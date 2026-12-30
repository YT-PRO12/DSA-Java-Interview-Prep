import java.util.Arrays;
import java.util.List;

public class RegressionTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution.findMinHeightTrees(4, new int[][]{{1, 0}, {1, 2}, {1, 3}})
                .equals(List.of(1)), "a star has its center as the only root");
        check(solution.findMinHeightTrees(6, new int[][]{{3, 0}, {3, 1}, {3, 2}, {3, 4}, {5, 4}})
                .equals(List.of(3, 4)), "a two-center tree must return both centers");
        check(solution.findMinHeightTrees(1, new int[0][2]).equals(List.of(0)),
                "a single vertex is its own minimum-height root");
        check(solution.findMinHeightTrees(2, new int[][]{{0, 1}}).equals(List.of(0, 1)),
                "both endpoints are centers of a two-node tree");

        boolean malformed = false;
        try {
            solution.findMinHeightTrees(3, new int[][]{{0, 1}});
        } catch (IllegalArgumentException expected) {
            malformed = true;
        }
        check(malformed, "an invalid edge count must be rejected");
    }
}
