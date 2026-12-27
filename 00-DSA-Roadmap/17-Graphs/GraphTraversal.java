import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

/** Iterative graph traversal examples for simple undirected graphs. */
public final class GraphTraversal {
    public static List<Integer> depthFirst(List<List<Integer>> graph, int start) {
        validateGraphAndStart(graph, start);

        boolean[] visited = new boolean[graph.size()];
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int current = stack.pop();
            if (visited[current]) {
                continue;
            }

            visited[current] = true;
            order.add(current);

            List<Integer> neighbors = graph.get(current);
            // Push in reverse so visitation follows the list's natural order.
            for (int index = neighbors.size() - 1; index >= 0; index--) {
                int neighbor = neighbors.get(index);
                validateNeighbor(graph, neighbor);
                if (!visited[neighbor]) {
                    stack.push(neighbor);
                }
            }
        }

        return order;
    }

    public static boolean hasUndirectedCycle(List<List<Integer>> graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null");
        }

        boolean[] visited = new boolean[graph.size()];
        int[] parent = new int[graph.size()];
        Arrays.fill(parent, -1);

        // Visit every component, not just the component containing vertex 0.
        for (int start = 0; start < graph.size(); start++) {
            if (visited[start]) {
                continue;
            }

            Queue<Integer> queue = new ArrayDeque<>();
            visited[start] = true;
            queue.offer(start);

            while (!queue.isEmpty()) {
                int current = queue.poll();
                for (int neighbor : graph.get(current)) {
                    validateNeighbor(graph, neighbor);

                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        parent[neighbor] = current;
                        queue.offer(neighbor);
                    } else if (neighbor != parent[current]) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    /**
     * Detects a directed cycle with iterative three-state DFS.
     *
     * State 0 is unvisited, state 1 is on the active DFS path, and state 2
     * is fully processed. An edge to state 1 is a back edge and proves a cycle.
     */
    public static boolean hasDirectedCycle(List<List<Integer>> graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null");
        }
        for (List<Integer> neighbors : graph) {
            if (neighbors == null) {
                throw new IllegalArgumentException("Adjacency lists cannot be null");
            }
        }

        byte[] state = new byte[graph.size()];
        for (int start = 0; start < graph.size(); start++) {
            if (state[start] != 0) {
                continue;
            }

            Deque<int[]> stack = new ArrayDeque<>();
            state[start] = 1;
            stack.push(new int[]{start, 0});

            while (!stack.isEmpty()) {
                int[] frame = stack.peek();
                int current = frame[0];
                List<Integer> neighbors = graph.get(current);

                if (frame[1] == neighbors.size()) {
                    state[current] = 2;
                    stack.pop();
                    continue;
                }

                int neighbor = neighbors.get(frame[1]++);
                validateNeighbor(graph, neighbor);

                if (state[neighbor] == 1) {
                    return true;
                }
                if (state[neighbor] == 0) {
                    state[neighbor] = 1;
                    stack.push(new int[]{neighbor, 0});
                }
            }
        }

        return false;
    }

    private static void validateGraphAndStart(List<List<Integer>> graph, int start) {
        if (graph == null || start < 0 || start >= graph.size()) {
            throw new IllegalArgumentException("A valid graph and start vertex are required");
        }
    }

    private static void validateNeighbor(List<List<Integer>> graph, int neighbor) {
        if (neighbor < 0 || neighbor >= graph.size()) {
            throw new IllegalArgumentException("Adjacency list contains an invalid vertex");
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> tree = List.of(
            List.of(1, 2),
            List.of(0, 3),
            List.of(0),
            List.of(1)
        );
        List<List<Integer>> cycle = List.of(
            List.of(1, 2),
            List.of(0, 2),
            List.of(0, 1),
            List.of()
        );

        List<Integer> expectedDfs = Arrays.asList(0, 1, 3, 2);
        if (!depthFirst(tree, 0).equals(expectedDfs)) {
            throw new AssertionError("Unexpected DFS order");
        }
        if (hasUndirectedCycle(tree)) {
            throw new AssertionError("A tree must not contain a cycle");
        }
        if (!hasUndirectedCycle(cycle)) {
            throw new AssertionError("The triangle must contain a cycle");
        }

        System.out.println("DFS: " + depthFirst(tree, 0));
        System.out.println("Tree has cycle: " + hasUndirectedCycle(tree));
        System.out.println("Triangle has cycle: " + hasUndirectedCycle(cycle));
    }
}
