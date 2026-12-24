import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/** Breadth-first traversal for a zero-indexed adjacency-list graph. */
public final class GraphBFS {
    public static List<Integer> traverse(List<List<Integer>> graph, int start) {
        if (graph == null || start < 0 || start >= graph.size()) {
            throw new IllegalArgumentException("A valid graph and start vertex are required");
        }

        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();

        visited[start] = true;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            order.add(current);

            for (int neighbor : graph.get(current)) {
                if (neighbor < 0 || neighbor >= graph.size()) {
                    throw new IllegalArgumentException("Adjacency list contains an invalid vertex");
                }
                if (!visited[neighbor]) {
                    // Mark on enqueue so each vertex enters the queue once.
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }

        return order;
    }

    public static void main(String[] args) {
        List<List<Integer>> graph = List.of(
            List.of(1, 2),
            List.of(0, 3),
            List.of(0, 3),
            List.of(1, 2)
        );

        List<Integer> actual = traverse(graph, 0);
        List<Integer> expected = Arrays.asList(0, 1, 2, 3);
        if (!actual.equals(expected)) {
            throw new AssertionError("Unexpected BFS order: " + actual);
        }
        System.out.println(actual);
    }
}
