class Solution {
    private int[] dr = { -1, 1, 0, 0 };
    private int[] dc = { 0, 0, -1, 1 };

    private int[][] bfs(Queue<int[]> q, boolean[][] visited, int[][] mat, int m, int n) {
        int dist = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            dist++;

            for (int s = 0; s < size; s++) {
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];

                for (int k = 0; k < 4; k++) {
                    int nr = r + dr[k];
                    int nc = c + dc[k];

                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && !visited[nr][nc]) {
                        visited[nr][nc] = true;
                        mat[nr][nc] = dist;
                        q.add(new int[] { nr, nc });
                    }
                }
            }
        }

        return mat;
    }

    public int[][] updateMatrix(int[][] mat) {
        Queue<int[]> q = new LinkedList<>();
        int m = mat.length;
        int n = mat[0].length;
        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0) {
                    q.add(new int[] { i, j });
                    visited[i][j] = true;
                }
            }
        }

        return bfs(q, visited, mat, m, n);
    }
}
