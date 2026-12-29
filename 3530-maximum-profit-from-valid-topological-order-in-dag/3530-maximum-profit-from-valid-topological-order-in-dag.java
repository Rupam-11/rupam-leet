import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }

        int total = 1 << n;
        int[] dp = new int[total];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {
            int cur = dp[mask];
            if (cur == -1) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            int rem = ((total - 1) ^ mask);
            while (rem != 0) {
                int bit = rem & -rem;
                int v = Integer.numberOfTrailingZeros(bit);
                if ((mask & pre[v]) == pre[v]) {
                    int nextMask = mask | bit;
                    int val = cur + score[v] * pos;
                    if (val > dp[nextMask]) {
                        dp[nextMask] = val;
                    }
                }
                rem ^= bit;
            }
        }

        return dp[total - 1];
    }
}