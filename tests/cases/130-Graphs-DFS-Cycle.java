import java.util.List;

public class RegressionTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        List<List<Integer>> tree = List.of(
            List.of(1, 2),
            List.of(0, 3),
            List.of(0),
            List.of(1),
            List.of()
        );
        check(GraphTraversal.depthFirst(tree, 0).equals(List.of(0, 1, 3, 2)),
              "iterative DFS must preserve neighbor traversal order");
        check(!GraphTraversal.hasUndirectedCycle(tree),
              "a disconnected tree must remain acyclic");

        List<List<Integer>> disconnectedCycle = List.of(
            List.of(1), List.of(0),
            List.of(3, 4), List.of(2, 4), List.of(2, 3)
        );
        check(GraphTraversal.hasUndirectedCycle(disconnectedCycle),
              "cycle detection must inspect components after the first");

        check(GraphTraversal.hasUndirectedCycle(List.of(List.of(0))),
              "a self-loop is a cycle");

        boolean invalidNeighbor = false;
        try {
            GraphTraversal.depthFirst(List.of(List.of(2)), 0);
        } catch (IllegalArgumentException expected) {
            invalidNeighbor = true;
        }
        check(invalidNeighbor, "DFS must reject invalid adjacency entries");

        boolean invalidGraph = false;
        try {
            GraphTraversal.hasUndirectedCycle(null);
        } catch (IllegalArgumentException expected) {
            invalidGraph = true;
        }
        check(invalidGraph, "reject null graph");
    }
}