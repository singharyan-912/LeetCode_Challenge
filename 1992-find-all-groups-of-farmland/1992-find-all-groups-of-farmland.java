import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution {
    private static final int[][] DIRS = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r1 = 0; r1 < m; r1++) {
            for (int c1 = 0; c1 < n; c1++) {
                if (land[r1][c1] == 1) {
                    int[] coords = bfs(land, r1, c1, m, n);
                    result.add(coords);
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }

    private int[] bfs(int[][] land, int r1, int c1, int m, int n) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[] { r1, c1 });
        land[r1][c1] = 0;

        int r2 = r1;
        int c2 = c1;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];

            r2 = Math.max(r2, r);
            c2 = Math.max(c2, c);

            for (int[] dir : DIRS) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr >= 0 && nr < m && nc >= 0 && nc < n && land[nr][nc] == 1) {
                    land[nr][nc] = 0;
                    queue.offer(new int[] { nr, nc });
                }
            }
        }

        return new int[] { r1, c1, r2, c2 };
    }
}