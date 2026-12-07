class Solution {
    int solve(int nums[], int limit, int i, int[] dp) {
        if (i >= limit)
            return 0;
        if (dp[i] != -1)
            return dp[i];
        int take = nums[i] + solve(nums, limit, i + 2, dp);
        int skip = solve(nums, limit, i + 1, dp);
        return dp[i] = Math.max(take, skip);
    }

    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return nums[0];
        int[] dp1 = new int[n + 1];
        int[] dp2 = new int[n + 1];
        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);
        return Math.max(solve(nums, n - 1, 0, dp1), solve(nums, n, 1, dp2));
    }
}
