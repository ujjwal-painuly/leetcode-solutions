import java.util.*;

class Solution {
    // i pe khatam hone wali run, diff = d
    int left(int[] nums, int i, long d, int[] dp) {
        if (i < 1) return 1;
        // d match nahi karta toh run yahin ruk gayi, cache mat chhuo
        if ((long) nums[i] - nums[i - 1] != d) return 1;
        // yahan d == nums[i]-nums[i-1], yaani d ab i se fixed hai, cache safe hai
        if (dp[i] != -1) return dp[i];
        return dp[i] = 1 + left(nums, i - 1, d, dp);
    }

    // i se shuru hone wali run, diff = d
    int right(int[] nums, int i, long d, int[] dp) {
        if (i + 1 >= nums.length) return 1;
        if ((long) nums[i + 1] - nums[i] != d) return 1;
        if (dp[i] != -1) return dp[i];
        return dp[i] = 1 + right(nums, i + 1, d, dp);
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
            if (i >= 2) {
                long d = (long) nums[i - 1] - nums[i - 2];
                ans = Math.max(ans, left(nums, i - 1, d, dp) + 1);
            }
            if (i + 2 < n) {
                long d = (long) nums[i + 2] - nums[i + 1];
                ans = Math.max(ans, right(nums, i + 1, d, dp2) + 1);
            }
            if (i >= 1 && i + 1 < n) {
                long diff = (long) nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    long d = diff / 2;
                    int l = left(nums, i - 1, d, dp);
                    int r = right(nums, i + 1, d, dp2);
                    ans = Math.max(ans, l + 1 + r);
                }
            }
        }
        return ans;
    }
}