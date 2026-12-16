class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int cur = 1;
        int prev = 0;
        int ans = 1;
        boolean join = false;

        for (int i = 1; i < n; i++) {

            if (nums[i - 1] <= nums[i]) {
                cur++;
                // break wala element replace karke jodna: nums[k-1] <= nums[k+1]
                if (cur == 2 && prev > 0 && nums[i - 2] <= nums[i]) {
                    join = true;
                }
            } else {
                prev = cur;
                cur = 1;
                // nums[k-1] replace karke jodna: nums[k-2] <= nums[k]
                join = (prev == 1 || nums[i - 2] <= nums[i]);
            }

            ans = Math.max(ans, Math.min(n, cur + 1));
            ans = Math.max(ans, Math.min(n, prev + 1));
            if (join) {
                ans = Math.max(ans, prev + cur);
            }
        }

        return ans;
    }
}