import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        if (graph == null) throw new IllegalArgumentException("Graph is required");
        int n = graph.length;
        List<List<Integer>> reverse = new ArrayList<>(n);
        for (int node = 0; node < n; node++) reverse.add(new ArrayList<>());
        int[] remainingOutgoing = new int[n];

        for (int node = 0; node < n; node++) {
            if (graph[node] == null) throw new IllegalArgumentException("Adjacency lists cannot be null");
            remainingOutgoing[node] = graph[node].length;
            for (int neighbor : graph[node]) {
                if (neighbor < 0 || neighbor >= n) {
                    throw new IllegalArgumentException("Neighbor is outside the graph");
                }
                reverse.get(neighbor).add(node);
            }
        }

        Queue<Integer> terminal = new ArrayDeque<>();
        for (int node = 0; node < n; node++) {
            if (remainingOutgoing[node] == 0) terminal.offer(node);
        }

        boolean[] safe = new boolean[n];
        while (!terminal.isEmpty()) {
            int node = terminal.poll();
            safe[node] = true;
            for (int predecessor : reverse.get(node)) {
                if (--remainingOutgoing[predecessor] == 0) terminal.offer(predecessor);
            }
        }

        List<Integer> answer = new ArrayList<>();
        for (int node = 0; node < n; node++) {
            if (safe[node]) answer.add(node);
        }
        return answer;
    }
}
