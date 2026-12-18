import java.util.*;

class Solution {
    // L(i): i pe khatam hone wali run, diff = nums[i]-nums[i-1]
    int left(int[] nums, int i, int[] dp) {
        if (i == 0) return 1;
        if (i == 1) return 2;
        if (dp[i] != -1) return dp[i];
        int ans = 2;
        if (nums[i] - nums[i-1] == nums[i-1] - nums[i-2]) {
            ans = 1 + left(nums, i-1, dp);
        }
        return dp[i] = ans;
    }

    // R(i): i se shuru hone wali run, diff = nums[i+1]-nums[i]
    int right(int[] nums, int i, int[] dp) {
        int n = nums.length;
        if (i == n-1) return 1;
        if (i == n-2) return 2;
        if (dp[i] != -1) return dp[i];
        int ans = 2;
        if (nums[i+1] - nums[i] == nums[i+2] - nums[i+1]) {
            ans = 1 + right(nums, i+1, dp);
        }
        return dp[i] = ans;
    }

    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;
        int ans = 2;
        int[] dp = new int[n];
        int[] dp2 = new int[n];
        Arrays.fill(dp, -1);
        Arrays.fill(dp2, -1);

        for (int i = 0; i < n; i++) {
            // i ko change karke left run badhao
            if (i >= 2) {
                ans = Math.max(ans, left(nums, i-1, dp) + 1);
            }
            // i ko change karke right run badhao
            if (i + 2 < n) {
                ans = Math.max(ans, right(nums, i+1, dp2) + 1);
            }
            // beech ka i change karke dono run jodo
            if (i >= 1 && i + 1 < n) {
                long diff = (long) nums[i+1] - nums[i-1];
                if (diff % 2 == 0) {
                    long d = diff / 2;
                    int l = 1;
                    if (i >= 2 && (long) nums[i-1] - nums[i-2] == d) l = left(nums, i-1, dp);
                    int r = 1;
                    if (i + 2 < n && (long) nums[i+2] - nums[i+1] == d) r = right(nums, i+1, dp2);
                    ans = Math.max(ans, l + 1 + r);
                }
            }
        }
        return ans;
    }
}