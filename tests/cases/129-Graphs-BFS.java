import java.util.List;

public class RegressionTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        List<List<Integer>> graph = List.of(
            List.of(1, 2, 1),
            List.of(0, 3),
            List.of(0, 3),
            List.of(1, 2),
            List.of(5),
            List.of(4)
        );
        check(GraphBFS.traverse(graph, 0).equals(List.of(0, 1, 2, 3)),
              "BFS must visit by level and ignore duplicate queue entries");
        check(GraphBFS.traverse(graph, 4).equals(List.of(4, 5)),
              "BFS must stay inside the start component");

        boolean invalidStart = false;
        try {
            GraphBFS.traverse(graph, -1);
        } catch (IllegalArgumentException expected) {
            invalidStart = true;
        }
        check(invalidStart, "reject invalid start vertex");

        boolean invalidNeighbor = false;
        try {
            GraphBFS.traverse(List.of(List.of(1)), 0);
        } catch (IllegalArgumentException expected) {
            invalidNeighbor = true;
        }
        check(invalidNeighbor, "reject invalid adjacency entries");
    }
}