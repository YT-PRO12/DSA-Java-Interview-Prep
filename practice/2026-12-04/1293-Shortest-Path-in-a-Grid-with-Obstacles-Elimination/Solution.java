import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    public int shortestPath(int[][] grid, int k) {
        int rows = grid.length, cols = grid[0].length;
        if (rows == 1 && cols == 1) return 0;
        int[][] bestRemaining = new int[rows][cols];
        for (int r = 0; r < rows; r++) java.util.Arrays.fill(bestRemaining[r], -1);
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{0, 0, k, 0});
        bestRemaining[0][0] = k;

        while (!queue.isEmpty()) {
            int[] state = queue.poll();
            int row = state[0], col = state[1], remaining = state[2], steps = state[3];
            for (int d = 0; d < 4; d++) {
                int nr = row + DR[d], nc = col + DC[d];
                if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) continue;
                int nextRemaining = remaining - grid[nr][nc];
                if (nextRemaining < 0 || nextRemaining <= bestRemaining[nr][nc]) continue;
                int nextSteps = steps + 1;
                if (nr == rows - 1 && nc == cols - 1) return nextSteps;
                bestRemaining[nr][nc] = nextRemaining;
                queue.offer(new int[]{nr, nc, nextRemaining, nextSteps});
            }
        }
        return -1;
    }
}
