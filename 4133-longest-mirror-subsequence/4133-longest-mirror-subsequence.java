class Solution {
    int[][][] memo;

    int solve(int[] nums, int left, int right, int diff) {
        if (left > right) {
            if (diff == 0) return 0;
            return -1000000;
        }
        if (left == right) {
            if (diff == 0) return 1;
            return -1000000;
        }
        if (memo[left][right][diff + 1000] != Integer.MIN_VALUE) {
            return memo[left][right][diff + 1000];
        }

        int lefttake = 2 + solve(nums, left + 1, right - 1, diff + nums[left] - nums[right]);
        int leftskip = solve(nums, left + 1, right, diff);
        int rightskip = solve(nums, left, right - 1, diff);

        int ans = Math.max(lefttake, Math.max(leftskip, rightskip));
        memo[left][right][diff + 1000] = ans;
        return ans;
    }

    public int longestMirrorSubsequence(int[] nums) {
        int n = nums.length;
        memo = new int[n][n][2001];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < 2001; k++) {
                    memo[i][j][k] = Integer.MIN_VALUE;
                }
            }
        }
        int ans = solve(nums, 0, n - 1, 0);
        return Math.max(1, ans);
    }
}