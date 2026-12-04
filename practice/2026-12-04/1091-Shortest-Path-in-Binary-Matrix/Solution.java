import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    private static final int[] DR = {-1,-1,-1,0,0,1,1,1};
    private static final int[] DC = {-1,0,1,-1,1,-1,0,1};

    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (n == 0 || grid[0][0] != 0 || grid[n - 1][n - 1] != 0) return -1;
        int[][] distance = new int[n][n];
        Queue<Integer> queue = new ArrayDeque<>();
        distance[0][0] = 1;
        queue.offer(0);

        while (!queue.isEmpty()) {
            int cell = queue.poll();
            int row = cell / n;
            int col = cell % n;
            if (row == n - 1 && col == n - 1) return distance[row][col];
            for (int d = 0; d < 8; d++) {
                int nr = row + DR[d], nc = col + DC[d];
                if (nr < 0 || nr >= n || nc < 0 || nc >= n
                    || grid[nr][nc] != 0 || distance[nr][nc] != 0) continue;
                distance[nr][nc] = distance[row][col] + 1;
                queue.offer(nr * n + nc);
            }
        }
        return -1;
    }
}
