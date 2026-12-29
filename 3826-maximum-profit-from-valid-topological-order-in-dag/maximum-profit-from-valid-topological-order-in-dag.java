import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            prereq[e[1]] |= (1 << e[0]);
        }

        int full = (1 << n) - 1;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;
            int rem = full ^ mask;

            while (rem != 0) {
                int lsb = rem & -rem;
                int v = Integer.numberOfTrailingZeros(lsb);
                rem ^= lsb;

                if ((mask & prereq[v]) == prereq[v]) {
                    dp[mask | lsb] = Math.max(dp[mask | lsb], dp[mask] + pos * score[v]);
                }
            }
        }

        return dp[full];
    }
}