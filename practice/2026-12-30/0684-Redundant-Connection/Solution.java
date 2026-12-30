class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        if (edges == null) throw new IllegalArgumentException("Edges are required");
        int maxLabel = 0;
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2 || edge[0] <= 0 || edge[1] <= 0) {
                throw new IllegalArgumentException("Each edge must contain two positive labels");
            }
            maxLabel = Math.max(maxLabel, Math.max(edge[0], edge[1]));
        }

        int[] parent = new int[maxLabel + 1];
        int[] size = new int[maxLabel + 1];
        for (int label = 1; label <= maxLabel; label++) {
            parent[label] = label;
            size[label] = 1;
        }

        for (int[] edge : edges) {
            int first = find(parent, edge[0]);
            int second = find(parent, edge[1]);
            if (first == second) return new int[]{edge[0], edge[1]};
            if (size[first] < size[second]) {
                int swap = first;
                first = second;
                second = swap;
            }
            parent[second] = first;
            size[first] += size[second];
        }
        return new int[0];
    }

    private int find(int[] parent, int vertex) {
        while (parent[vertex] != vertex) {
            parent[vertex] = parent[parent[vertex]];
            vertex = parent[vertex];
        }
        return vertex;
    }
}
