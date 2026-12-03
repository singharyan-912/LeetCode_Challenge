import java.util.LinkedList;
import java.util.Queue;

class Solution {
    private static final int[] dr = { -1, 1, 0, 0 };
    private static final int[] dc = { 0, 0, -1, 1 };

    public boolean containsCycle(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] vis = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!vis[i][j] && bfs(i, j, vis, m, n, grid)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean bfs(int sr, int sc, boolean[][] vis, int m, int n, char[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        vis[sr][sc] = true;
        q.add(new int[] { sr, sc, -1, -1 });

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int cr = curr[0];
            int cc = curr[1];
            int pr = curr[2];
            int pc = curr[3];

            for (int k = 0; k < 4; k++) {
                int nr = cr + dr[k];
                int nc = cc + dc[k];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }
                if (grid[nr][nc] != grid[cr][cc]) {
                    continue;
                }
                if (nr == pr && nc == pc) {
                    continue;
                }
                if (vis[nr][nc]) {
                    return true;
                }

                vis[nr][nc] = true;
                q.add(new int[] { nr, nc, cr, cc });
            }
        }
        return false;
    }
}