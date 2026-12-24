import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A small undirected, unweighted graph backed by an adjacency list.
 * Vertices are numbered from 0 to vertexCount - 1.
 */
public final class GraphAdjacencyList {
    private final List<List<Integer>> adjacency;

    public GraphAdjacencyList(int vertexCount) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("Vertex count cannot be negative");
        }

        adjacency = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            adjacency.add(new ArrayList<>());
        }
    }

    public int vertexCount() {
        return adjacency.size();
    }

    public void addUndirectedEdge(int first, int second) {
        validateVertex(first);
        validateVertex(second);

        adjacency.get(first).add(second);
        adjacency.get(second).add(first);
    }

    public List<Integer> neighborsOf(int vertex) {
        validateVertex(vertex);
        return Collections.unmodifiableList(adjacency.get(vertex));
    }

    private void validateVertex(int vertex) {
        if (vertex < 0 || vertex >= adjacency.size()) {
            throw new IllegalArgumentException("Vertex is outside the graph");
        }
    }

    public static void main(String[] args) {
        GraphAdjacencyList graph = new GraphAdjacencyList(4);
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(0, 2);
        graph.addUndirectedEdge(1, 3);
        graph.addUndirectedEdge(2, 3);

        List<Integer> expected = List.of(1, 2);
        if (!graph.neighborsOf(0).equals(expected)) {
            throw new AssertionError("Unexpected neighbors for vertex 0");
        }

        for (int vertex = 0; vertex < graph.vertexCount(); vertex++) {
            System.out.println(vertex + ": " + graph.neighborsOf(vertex));
        }
    }
}
