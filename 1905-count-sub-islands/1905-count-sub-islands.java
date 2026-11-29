class Solution {
    void bfs(int startR, int startC, boolean[][] vis, int m, int n,
            int[] dr, int[] dc, int[][] grid1, int[][] grid2) {
        Queue<int[]> q = new LinkedList<>();
        vis[startR][startC] = true;
        q.add(new int[] { startR, startC });

        boolean isSubIsland = (grid1[startR][startC] == 1);

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];

            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];

                if (nr >= 0 && nr < m && nc >= 0 && nc < n
                        && grid2[nr][nc] == 1 && !vis[nr][nc]) {
                    vis[nr][nc] = true;
                    q.add(new int[] { nr, nc });

                    if (grid1[nr][nc] == 0) {
                        isSubIsland = false;
                    }
                }
            }
        }

        if (isSubIsland) {
            subIslandCount++;
        }
    }

    int subIslandCount = 0;

    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int m = grid2.length;
        int n = grid2[0].length;
        subIslandCount = 0;
        boolean[][] vis = new boolean[m][n];
        int[] dr = { -1, 1, 0, 0 };
        int[] dc = { 0, 0, -1, 1 };

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid2[i][j] == 1 && !vis[i][j]) {
                    bfs(i, j, vis, m, n, dr, dc, grid1, grid2);
                }
            }
        }
        return subIslandCount;
    }
}
