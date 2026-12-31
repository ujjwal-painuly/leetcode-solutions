class Solution {
    public long minCost(int[] nums, int[] cost) {
        int l = 1;
        int r = 1000000;

        while (l < r) {
            int mid = (l + r) / 2;

            if (find(nums, cost, mid) > find(nums, cost, mid + 1)) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }

        return find(nums, cost, l);
    }

    public long find(int[] nums, int[] cost, int target) {
        long sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += (long) Math.abs(nums[i] - target) * cost[i];
        }

        return sum;
    }
}