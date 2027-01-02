public class RegressionTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void checkInvalidNeighbor(Solution solution, int neighbor) {
        try {
            solution.isBipartite(new int[][]{{neighbor}, {}});
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Expected rejection of neighbor " + neighbor);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution.isBipartite(new int[][]{{1, 3}, {0, 2}, {1, 3}, {0, 2}}),
                "an even cycle is bipartite");
        check(!solution.isBipartite(new int[][]{{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}}),
                "an odd cycle is not bipartite");
        check(solution.isBipartite(new int[][]{{}, {2}, {1}, {}}),
                "disconnected components and isolated vertices must be colored");
        check(!solution.isBipartite(new int[][]{{0}}),
                "a self-loop makes a graph non-bipartite");
        check(solution.isBipartite(new int[0][0]),
                "an empty graph is bipartite");
        check(solution.isBipartite(new int[][]{{1}, {0}}),
                "both endpoints of a single edge are valid");
        checkInvalidNeighbor(solution, -1);
        checkInvalidNeighbor(solution, 2);
    }
}
