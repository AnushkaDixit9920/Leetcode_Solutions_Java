import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1];
        long[] C = new long[n + 1];
        
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        long totalCost = C[n];
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int j = 1; j <= n; j++) {
            for (int l = 0; l < j; l++) {
                long cur = dp[l] + P[j] * (C[j] - C[l]) + (long) k * (totalCost - C[l]);
                dp[j] = Math.min(dp[j], cur);
            }
        }

        return dp[n];
    }
}