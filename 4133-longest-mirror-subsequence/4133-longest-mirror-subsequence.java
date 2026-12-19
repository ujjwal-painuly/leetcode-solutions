class Solution {
    int[][][][] memo;
    int n;

    int solve(int[] nums, int i, int cnt, int sum, int phase) {
        if (i == n) {
            if (cnt == 0 && sum == 0) return 0;
            return -1000000;
        }
        if (memo[phase][i][cnt][sum + 1000] != Integer.MIN_VALUE) {
            return memo[phase][i][cnt][sum + 1000];
        }

        int ans = solve(nums, i + 1, cnt, sum, phase);   // skip

        if (phase == 0) {
            if (cnt < n / 2) {
                ans = Math.max(ans, 1 + solve(nums, i + 1, cnt + 1, sum + nums[i], 0));  // first half
            }
            ans = Math.max(ans, solve(nums, i, cnt, sum, 1));          // no middle, phase badlo
            ans = Math.max(ans, 1 + solve(nums, i + 1, cnt, sum, 1));  // nums[i] middle
        } else {
            if (cnt > 0) {
                ans = Math.max(ans, 1 + solve(nums, i + 1, cnt - 1, sum - nums[i], 1));  // second half
            }
        }

        memo[phase][i][cnt][sum + 1000] = ans;
        return ans;
    }

    public int longestMirrorSubsequence(int[] nums) {
        n = nums.length;
        memo = new int[2][n + 1][n / 2 + 2][2001];
        for (int[][][] a : memo)
            for (int[][] b : a)
                for (int[] c : b)
                    java.util.Arrays.fill(c, Integer.MIN_VALUE);

        return solve(nums, 0, 0, 0, 0);
    }
}