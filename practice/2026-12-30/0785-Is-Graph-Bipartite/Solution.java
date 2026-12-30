import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    public boolean isBipartite(int[][] graph) {
        if (graph == null) throw new IllegalArgumentException("Graph is required");
        int n = graph.length;
        for (int[] neighbors : graph) {
            if (neighbors == null) throw new IllegalArgumentException("Adjacency lists cannot be null");
            for (int neighbor : neighbors) {
                if (neighbor < 0 || neighbor >= n) {
                    throw new IllegalArgumentException("Neighbor is outside the graph");
                }
            }
        }

        int[] color = new int[n];
        Queue<Integer> queue = new ArrayDeque<>();
        for (int start = 0; start < n; start++) {
            if (color[start] != 0) continue;
            color[start] = 1;
            queue.offer(start);
            while (!queue.isEmpty()) {
                int node = queue.poll();
                for (int neighbor : graph[node]) {
                    if (color[neighbor] == 0) {
                        color[neighbor] = -color[node];
                        queue.offer(neighbor);
                    } else if (color[neighbor] == color[node]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
