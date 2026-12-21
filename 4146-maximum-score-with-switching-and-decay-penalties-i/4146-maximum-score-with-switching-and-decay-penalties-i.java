class Solution {
    long solve(int[][] e, int[][] t, int[] d, int i, int prev, int k, long[][][] dp) {
        if (i == e.length) {
            return 0;
        }

        if (dp[i][prev + 1][k] != Long.MIN_VALUE) {
            return dp[i][prev + 1][k];
        }

        long score = Long.MIN_VALUE;

        for (int j = 0; j < 3; j++) {
            long p = 0;
            int newk = k;

            if (prev == -1) {
                p = t[0][0];
                newk = 1;
            } else if (prev == j) {
                p = d[j] * k;
                newk = k + 1;
            } else {
                p = t[prev][j];
              newk = 1;
            }

            long next = e[i][j] - p +
                    solve(e, t, d, i + 1, j, newk, dp);

            score = Math.max(score, next);
        }

        return dp[i][prev + 1][k] = score;
    }

    public long maxScore(int[][] e, int[][] t, int[] d) {
        long ans = Long.MIN_VALUE;
        int k = 0;

        int n = e.length;

        long[][][] dp = new long[n][4][n + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 4; j++) {
                Arrays.fill(dp[i][j], Long.MIN_VALUE);
            }
        }

        long z = Math.max(ans, solve(e, t, d, 0, -1, k, dp));

        return z;
    }
}