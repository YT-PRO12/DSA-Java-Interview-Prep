import java.util.Arrays;

class Solution {
    private static final long INF = Long.MAX_VALUE / 4;

    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        if (n < 1 || n > 100 || edges == null || distanceThreshold < 0) {
            throw new IllegalArgumentException("Invalid graph dimensions or threshold");
        }

        long[][] distance = new long[n][n];
        for (int city = 0; city < n; city++) {
            Arrays.fill(distance[city], INF);
            distance[city][city] = 0;
        }

        for (int[] edge : edges) {
            if (edge == null || edge.length != 3
                    || edge[0] < 0 || edge[0] >= n
                    || edge[1] < 0 || edge[1] >= n
                    || edge[2] <= 0) {
                throw new IllegalArgumentException("Invalid weighted edge");
            }

            int from = edge[0];
            int to = edge[1];
            long weight = edge[2];
            distance[from][to] = Math.min(distance[from][to], weight);
            distance[to][from] = Math.min(distance[to][from], weight);
        }

        // Floyd-Warshall: after each intermediate city, distances are optimal
        // among paths whose internal vertices belong to the processed prefix.
        for (int via = 0; via < n; via++) {
            for (int from = 0; from < n; from++) {
                if (distance[from][via] == INF) continue;
                for (int to = 0; to < n; to++) {
                    if (distance[via][to] == INF) continue;
                    long candidate = distance[from][via] + distance[via][to];
                    if (candidate < distance[from][to]) {
                        distance[from][to] = candidate;
                    }
                }
            }
        }

        int answer = -1;
        int fewestReachable = Integer.MAX_VALUE;
        for (int city = 0; city < n; city++) {
            int reachable = 0;
            for (int other = 0; other < n; other++) {
                if (other != city && distance[city][other] <= distanceThreshold) {
                    reachable++;
                }
            }
            // The problem asks for the greatest city index when counts tie.
            if (reachable <= fewestReachable) {
                fewestReachable = reachable;
                answer = city;
            }
        }
        return answer;
    }
}
