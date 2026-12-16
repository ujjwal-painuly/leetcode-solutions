class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int curLen = 1;
        int prevLen = 0;
        int ans = 1;
        boolean merge = false;

        for (int i = 1; i < n; i++) {

            if (nums[i - 1] <= nums[i]) {
                curLen++;
            } else {
                // break aaya: nums[i-1] > nums[i]
                prevLen = curLen;
                curLen = 1;

                // Explore merging
                boolean changeLeft = (i < 2) || nums[i - 2] <= nums[i];             // nums[i-1] replace
                boolean changeCurr = (i + 1 < n) && nums[i - 1] <= nums[i + 1];     // nums[i] replace

                merge = changeLeft || changeCurr;
            }

            // merge nahi hua to bhi ek element badal ke +1 mil jata hai
            ans = Math.max(ans, Math.min(n, Math.max(prevLen, curLen) + 1));

            if (merge) {
                ans = Math.max(ans, prevLen + curLen);
            }
        }

        return ans;
    }
}