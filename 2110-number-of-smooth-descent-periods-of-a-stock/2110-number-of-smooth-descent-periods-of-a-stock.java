class Solution {
    public long getDescentPeriods(int[] nums) {
        int n = nums.length;

        int j = 1;
        long ans = 1;
        long count = 1;

        while (j < n) {

            if (nums[j - 1] - nums[j] == 1) {
                count++;
            } else {
                count = 1;
            }

            ans += count;
            j++;
        }

        return ans;
    }
}