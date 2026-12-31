class Solution {
    int[] dr = { -1, 1, 0, 0 };
    int[] dc = { 0, 0, -1, 1 };

    void bfs(Queue<int[]> q, boolean[][] vis, int n, int m, int[][] grid) {
        while (!q.isEmpty()) {
            int size = q.size();
            List<int[]> toMark = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];
                int color = grid[r][c];

                for (int k = 0; k < 4; k++) {
                    int nr = r + dr[k];
                    int nc = c + dc[k];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < m && !vis[nr][nc]) {
                        if (color > grid[nr][nc]) {
                            grid[nr][nc] = color;
                            toMark.add(new int[] { nr, nc });
                        }
                    }
                }
            }

            for (int[] cell : toMark) {
                int r = cell[0], c = cell[1];
                if (!vis[r][c]) {
                    vis[r][c] = true;
                    q.add(new int[] { r, c });
                }
            }
        }
    }

    public int[][] colorGrid(int n, int m, int[][] sources) {
        int[][] grid = new int[n][m];
        boolean[][] vis = new boolean[n][m];
        Queue<int[]> q = new LinkedList<>();

        for (int[] s : sources) {
            int r = s[0];
            int c = s[1];
            int color = s[2];
            grid[r][c] = Math.max(grid[r][c], color);
            if (!vis[r][c]) {
                q.add(new int[] { r, c });
                vis[r][c] = true;
            }
        }

        bfs(q, vis, n, m, grid);
        return grid;
    }
}
