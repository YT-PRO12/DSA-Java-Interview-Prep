class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if (n < 0 || edges == null || source < 0 || source >= n
                || destination < 0 || destination >= n) {
            throw new IllegalArgumentException("Invalid graph dimensions or endpoint");
        }
        int[] parent = new int[n];
        int[] size = new int[n];
        for (int vertex = 0; vertex < n; vertex++) {
            parent[vertex] = vertex;
            size[vertex] = 1;
        }

        for (int[] edge : edges) {
            if (edge == null || edge.length != 2
                    || edge[0] < 0 || edge[0] >= n
                    || edge[1] < 0 || edge[1] >= n) {
                throw new IllegalArgumentException("Invalid graph edge");
            }
            union(parent, size, edge[0], edge[1]);
        }
        return find(parent, source) == find(parent, destination);
    }

    private int find(int[] parent, int vertex) {
        while (parent[vertex] != vertex) {
            parent[vertex] = parent[parent[vertex]];
            vertex = parent[vertex];
        }
        return vertex;
    }

    private void union(int[] parent, int[] size, int first, int second) {
        int rootFirst = find(parent, first);
        int rootSecond = find(parent, second);
        if (rootFirst == rootSecond) return;
        if (size[rootFirst] < size[rootSecond]) {
            int swap = rootFirst;
            rootFirst = rootSecond;
            rootSecond = swap;
        }
        parent[rootSecond] = rootFirst;
        size[rootFirst] += size[rootSecond];
    }
}
