import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if (n <= 0 || edges == null || edges.length != n - 1) {
            throw new IllegalArgumentException("A tree must have n vertices and n - 1 edges");
        }
        if (n == 1) return new ArrayList<>(List.of(0));

        List<List<Integer>> graph = new ArrayList<>(n);
        for (int vertex = 0; vertex < n; vertex++) graph.add(new ArrayList<>());
        int[] degree = new int[n];

        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("Each edge must contain two vertices");
            }
            int first = edge[0], second = edge[1];
            if (first < 0 || first >= n || second < 0 || second >= n || first == second) {
                throw new IllegalArgumentException("Edge endpoint is invalid");
            }
            graph.get(first).add(second);
            graph.get(second).add(first);
            degree[first]++;
            degree[second]++;
        }

        Queue<Integer> leaves = new ArrayDeque<>();
        for (int vertex = 0; vertex < n; vertex++) {
            if (degree[vertex] == 1) leaves.offer(vertex);
        }

        int remaining = n;
        while (remaining > 2) {
            int layerSize = leaves.size();
            if (layerSize == 0) {
                throw new IllegalArgumentException("Input edges do not form a tree");
            }
            remaining -= layerSize;
            for (int i = 0; i < layerSize; i++) {
                int leaf = leaves.poll();
                for (int neighbor : graph.get(leaf)) {
                    if (--degree[neighbor] == 1) leaves.offer(neighbor);
                }
            }
        }

        if (leaves.size() != remaining) {
            throw new IllegalArgumentException("Input edges do not form a connected tree");
        }
        return new ArrayList<>(leaves);
    }
}
