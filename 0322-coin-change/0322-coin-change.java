import java.util.Arrays;

class Solution {
    private static final int INF = 1_000_000_000;

    private int solve(int[] coins, int amt, int i, int[][] memo) {
        if (amt == 0)
            return 0;
        if (amt < 0 || i >= coins.length)
            return INF;
        if (memo[i][amt] != -1)
            return memo[i][amt];

        int take = 1 + solve(coins, amt - coins[i], i, memo);
        int skip = solve(coins, amt, i + 1, memo);

        return memo[i][amt] = Math.min(take, skip);
    }

    public int coinChange(int[] coins, int amount) {
        int[][] memo = new int[coins.length][amount + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        int ans = solve(coins, amount, 0, memo);
        return ans >= INF ? -1 : ans;
    }
}