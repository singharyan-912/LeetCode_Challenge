
class Solution {
    int[] dr = { -1, 1, 0, 0 };
    int[] dc = { 0, 0, -1, 1 };

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        List<List<Integer>> ans = new ArrayList<>();

        int m = heights.length;
        int n = heights[0].length;

        boolean[][] pac = new boolean[m][n];
        boolean[][] atl = new boolean[m][n];

        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            q.add(new int[] { i, 0 });
            pac[i][0] = true;
        }

        for (int j = 0; j < n; j++) {
            if (!pac[0][j]) {
                q.add(new int[] { 0, j });
                pac[0][j] = true;
            }
        }

        bfs(q, heights, pac, m, n);

        for (int i = 0; i < m; i++) {
            if (!atl[i][n - 1]) {
                q.add(new int[] { i, n - 1 });
                atl[i][n - 1] = true;
            }
        }

        for (int j = 0; j < n; j++) {
            if (!atl[m - 1][j]) {
                q.add(new int[] { m - 1, j });
                atl[m - 1][j] = true;
            }
        }

        bfs(q, heights, atl, m, n);

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (pac[i][j] && atl[i][j]) {
                    ans.add(Arrays.asList(i, j));
                }
            }
        }

        return ans;
    }

    void bfs(Queue<int[]> q, int[][] heights,
            boolean[][] vis, int m, int n) {

        while (!q.isEmpty()) {
            int[] temp = q.poll();

            int r = temp[0];
            int c = temp[1];

            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];

                if (nr >= 0 && nr < m &&
                        nc >= 0 && nc < n &&
                        !vis[nr][nc] &&
                        heights[nr][nc] >= heights[r][c]) {

                    vis[nr][nc] = true;
                    q.add(new int[] { nr, nc });
                }
            }
        }
    }
}
