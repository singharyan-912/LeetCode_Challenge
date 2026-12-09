class Solution {
    int[] dr = { -1, 1, 0, 0 };
    int[] dc = { 0, 0, -1, 1 };

    boolean isBoundary(int r, int c, int m, int n, int[][] grid, int origColor) {
        if (r == 0 || r == m - 1 || c == 0 || c == n - 1) {
            return true;
        }
        for (int k = 0; k < 4; k++) {
            int nr = r + dr[k];
            int nc = c + dc[k];
            if (grid[nr][nc] != origColor) {
                return true;
            }
        }
        return false;
    }

    void bfs(Queue<int[]> q, boolean[][] vis, int[][] grid, int origColor, int color, int m, int n,
            List<int[]> borders) {
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];

            if (isBoundary(r, c, m, n, grid, origColor)) {
                borders.add(new int[] { r, c });
            }

            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && !vis[nr][nc] && grid[nr][nc] == origColor) {
                    vis[nr][nc] = true;
                    q.add(new int[] { nr, nc });
                }
            }
        }
    }

    public int[][] colorBorder(int[][] grid, int row, int col, int color) {
        int m = grid.length;
        int n = grid[0].length;
        int origColor = grid[row][col];
        Queue<int[]> q = new LinkedList<>();
        boolean[][] vis = new boolean[m][n];
        List<int[]> borders = new ArrayList<>();

        q.add(new int[] { row, col });
        vis[row][col] = true;

        bfs(q, vis, grid, origColor, color, m, n, borders);

        for (int[] cell : borders) {
            grid[cell[0]][cell[1]] = color;
        }
        return grid;
    }
}
