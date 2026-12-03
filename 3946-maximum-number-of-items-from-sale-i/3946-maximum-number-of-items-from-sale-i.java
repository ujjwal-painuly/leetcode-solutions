import java.util.*;

class Solution {

    int[][][] dp;

    int solve(int[][] nums, int b, int i, int[] cop, boolean bought) {

        if (b == 0 || i == nums.length) {
            return 0;
        }

     int state;

if (bought == true) {
    state = 1;
} else {
    state = 0;
}

        if (dp[i][state][b] != -1) {
            return dp[i][state][b];
        }

        int take = 0;

        // Take
        if (nums[i][1] <= b) {

            if (!bought) {

                take = cop[i] + 1 + solve(
                    nums, b - nums[i][1], i, cop, true
                );

            } else {

                take = 1 + solve(
                    nums, b - nums[i][1], i, cop, true
                );
            }
        }

        // Skip
        int skip = solve(nums, b, i + 1, cop, false);

        return dp[i][state][b] = Math.max(take, skip);
    }

    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int[] cop = new int[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (i != j &&
                    items[j][0] % items[i][0] == 0) {

                    cop[i]++;
                }
            }
        }

        dp = new int[n][2][budget + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }

        return solve(items, budget, 0, cop, false);
    }
}