class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1];
        long[] C = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 2;
        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int j = 1; j <= n; j++) {
            for (int i = 0; i < j; i++) {
                long cur = dp[i]
                        + P[j] * (C[j] - C[i])
                        + (long) k * (C[n] - C[i]);
                dp[j] = Math.min(dp[j], cur);
            }
        }
        return dp[n];
    }
}