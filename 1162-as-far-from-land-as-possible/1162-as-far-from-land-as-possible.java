class Solution {
    private int[] dr = { -1, 1, 0, 0 };
    private int[] dc = { 0, 0, -1, 1 };

    int bfs(Queue<int[]> q, boolean[][] vis, int[][] grid, int m, int n) {
        int maxdist = -1;
        while (!q.isEmpty()) {
            int size = q.size();
            maxdist++;
            for (int i = 0; i < size; i++) {
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];
                for (int k = 0; k < 4; k++) {
                    int nr = r + dr[k];
                    int nc = c + dc[k];
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && !vis[nr][nc] && grid[nr][nc] == 0) {
                        vis[nr][nc] = true;
                        q.add(new int[] { nr, nc });
                    }
                }
            }
        }
        return maxdist;
    }

    public int maxDistance(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        boolean[][] vis = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    q.add(new int[] { i, j });
                    vis[i][j] = true;
                }
            }
        }

        if (q.isEmpty() || q.size() == m * n) {
            return -1;
        }

        return bfs(q, vis, grid, m, n);
    }
}
