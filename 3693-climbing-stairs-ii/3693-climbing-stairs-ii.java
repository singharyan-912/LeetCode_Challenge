import java.util.Arrays;

class Solution {
    private long[] memo;

    private long solve(int n, int[] costs, int i) {
        if (i == n) {
            return 0L;
        }
        if (memo[i] != -1L) {
            return memo[i];
        }

        long minCost = Long.MAX_VALUE;
        int maxNext = Math.min(n, i + 3);
        for (int next = i + 1; next <= maxNext; next++) {
            long diff = next - i;

            long stepCost = costs[next - 1] + diff * diff;
            minCost = Math.min(minCost, stepCost + solve(n, costs, next));
        }

        return memo[i] = minCost;
    }

    public int climbStairs(int n, int[] costs) {
        memo = new long[n + 1];
        Arrays.fill(memo, -1L);
        return (int) solve(n, costs, 0);
    }
}