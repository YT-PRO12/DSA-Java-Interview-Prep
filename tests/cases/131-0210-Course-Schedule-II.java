import java.util.Arrays;

public class RegressionTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void verifyOrder(int[] order, int courses, int[][] prerequisites) {
        check(order.length == courses, "every course must appear exactly once");
        int[] position = new int[courses];
        boolean[] seen = new boolean[courses];
        for (int index = 0; index < order.length; index++) {
            int course = order[index];
            check(course >= 0 && course < courses, "course ID must be in range");
            check(!seen[course], "a course must not appear twice");
            seen[course] = true;
            position[course] = index;
        }
        for (int[] edge : prerequisites) {
            check(position[edge[1]] < position[edge[0]],
                  "each prerequisite must precede its dependent course");
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        int[][] chain = {{1, 0}, {2, 1}, {3, 2}};
        check(Arrays.equals(solution.findOrder(4, chain), new int[]{0, 1, 2, 3}),
              "a dependency chain must be emitted in prerequisite order");

        int[][] branching = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
        verifyOrder(solution.findOrder(4, branching), 4, branching);

        int[][] duplicateEdges = {{1, 0}, {1, 0}, {2, 1}};
        verifyOrder(solution.findOrder(3, duplicateEdges), 3, duplicateEdges);

        check(solution.findOrder(2, new int[][]{{1, 0}, {0, 1}}).length == 0,
              "a directed cycle must produce no ordering");
        check(solution.findOrder(1, new int[][]{{0, 0}}).length == 0,
              "a self-dependency must produce no ordering");
        check(solution.findOrder(0, new int[0][0]).length == 0,
              "zero courses have an empty valid ordering");

        boolean invalidId = false;
        try {
            solution.findOrder(2, new int[][]{{2, 0}});
        } catch (IllegalArgumentException expected) {
            invalidId = true;
        }
        check(invalidId, "out-of-range course IDs must be rejected");

        boolean malformedEdge = false;
        try {
            solution.findOrder(2, new int[][]{{1}});
        } catch (IllegalArgumentException expected) {
            malformedEdge = true;
        }
        check(malformedEdge, "malformed prerequisite pairs must be rejected");
    }
}
