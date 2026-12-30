import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    public int findCircleNum(int[][] isConnected) {
        if (isConnected == null) throw new IllegalArgumentException("Adjacency matrix is required");
        int n = isConnected.length;
        for (int row = 0; row < n; row++) {
            if (isConnected[row] == null || isConnected[row].length != n) {
                throw new IllegalArgumentException("Adjacency matrix must be square");
            }
        }

        boolean[] visited = new boolean[n];
        int provinces = 0;
        Queue<Integer> queue = new ArrayDeque<>();
        for (int start = 0; start < n; start++) {
            if (visited[start]) continue;
            provinces++;
            visited[start] = true;
            queue.offer(start);
            while (!queue.isEmpty()) {
                int city = queue.poll();
                for (int neighbor = 0; neighbor < n; neighbor++) {
                    if (isConnected[city][neighbor] == 1 && !visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }
        }
        return provinces;
    }
}
