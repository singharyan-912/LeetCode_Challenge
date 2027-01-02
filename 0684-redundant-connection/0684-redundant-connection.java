class Solution {
    private boolean solve(int curr, int target, boolean[] vis, List<List<Integer>> adj) {
        if (curr == target)
            return true;
        vis[curr] = true;
        for (int neigh : adj.get(curr)) {
            if (!vis[neigh]) {
                if (solve(neigh, target, vis, adj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            boolean[] vis = new boolean[n + 1];
            if (solve(u, v, vis, adj)) {
                return edge;
            }

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        return new int[0];
    }
}
