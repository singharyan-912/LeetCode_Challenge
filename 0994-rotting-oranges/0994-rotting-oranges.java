class Solution {
    private int[] dr = { -1, 1, 0, 0 };
    private int[] dc = { 0, 0, -1, 1 };
    private int fresh = 0;

    int bfs(boolean[][] vis, Queue<int[]> q, int[][] grid, int m, int n) {
        int min = 0;
        while (!q.isEmpty() && fresh > 0) {
            int size = q.size();
            for (int s = 0; s < size; s++) {
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];
                for (int k = 0; k < 4; k++) {
                    int nr = r + dr[k];
                    int nc = c + dc[k];
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && !vis[nr][nc] && grid[nr][nc] == 1) {
                        vis[nr][nc] = true;
                        fresh--;
                        q.add(new int[] { nr, nc });
                    }
                }
            }
            min++;
        }
        return fresh == 0 ? min : -1;
    }

    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] vis = new boolean[m][n];
        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    vis[i][j] = true;
                    q.add(new int[] { i, j });
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        if (fresh == 0)
            return 0;
        return bfs(vis, q, grid, m, n);
    }
}
