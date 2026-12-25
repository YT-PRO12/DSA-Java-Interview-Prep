import java.util.List;

public class RegressionTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        GraphAdjacencyList graph = new GraphAdjacencyList(4);
        check(graph.vertexCount() == 4, "vertex count");
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(0, 2);
        graph.addUndirectedEdge(2, 3);

        check(graph.neighborsOf(0).equals(List.of(1, 2)), "preserve insertion order");
        check(graph.neighborsOf(1).equals(List.of(0)), "store reverse edge");
        check(graph.neighborsOf(2).equals(List.of(0, 3)), "store both neighbors");

        boolean immutable = false;
        try {
            graph.neighborsOf(0).add(3);
        } catch (UnsupportedOperationException expected) {
            immutable = true;
        }
        check(immutable, "neighbor view must not expose mutable storage");

        boolean negativeCount = false;
        try {
            new GraphAdjacencyList(-1);
        } catch (IllegalArgumentException expected) {
            negativeCount = true;
        }
        check(negativeCount, "reject negative vertex count");

        boolean invalidVertex = false;
        try {
            graph.addUndirectedEdge(0, 4);
        } catch (IllegalArgumentException expected) {
            invalidVertex = true;
        }
        check(invalidVertex, "reject an out-of-range vertex");
        check(graph.neighborsOf(0).equals(List.of(1, 2)),
              "failed edge insertion must not partially mutate adjacency");
    }
}