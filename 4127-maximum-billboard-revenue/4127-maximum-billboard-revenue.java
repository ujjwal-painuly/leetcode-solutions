
class Solution {

    long[] dpRight;
    long[] dpLeft;

    int lowerBound(int[] nums, long target) {

        int lo = 0;
        int hi = nums.length;

        while (lo < hi) {

            int mid = lo + (hi - lo) / 2;

            if (nums[mid] >= target) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }

    int upperBound(int[] nums, long target) {

        int lo = 0;
        int hi = nums.length - 1;
        int ans = nums.length;

        while (lo <= hi) {

            int mid = lo + (hi - lo) / 2;

            if (nums[mid] > target) {
                ans = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return ans;
    }

    // Right side normal DP
    long solve(int[] nums, int[] cost, int gap, int i) {

        if (i >= nums.length) {
            return 0;
        }

        if (dpRight[i] != -1) {
            return dpRight[i];
        }

        long skip = solve(nums, cost, gap, i + 1);

        int j = lowerBound(nums, (long) nums[i] + gap);

        long take = cost[i] + solve(nums, cost, gap, j);

        return dpRight[i] = Math.max(take, skip);
    }

    // Left side normal DP
    long left(int[] nums, int[] cost, int gap, int i) {

        if (i <= 0) {
            return 0;
        }

        if (dpLeft[i] != -1) {
            return dpLeft[i];
        }

        long skip = left(nums, cost, gap, i - 1);

        int p = upperBound(nums, (long) nums[i - 1] - gap);

        long take = cost[i - 1] + left(nums, cost, gap, p);

        return dpLeft[i] = Math.max(take, skip);
    }

    public long maxRevenue(int[] positions, int[] revenue,
                           int gap, int boost) {

        int n = positions.length;

        dpRight = new long[n + 1];
        dpLeft = new long[n + 1];

        java.util.Arrays.fill(dpRight, -1);
        java.util.Arrays.fill(dpLeft, -1);

        // No digital billboard
        long ans = solve(positions, revenue, gap, 0);

        // Try every city as digital billboard
        for (int i = 0; i < n; i++) {

            int a = upperBound(
                positions, (long) positions[i] - 2L * gap
            );

            int b = lowerBound(
                positions, (long) positions[i] + 2L * gap
            );

            long leftRevenue = left(positions, revenue, gap, a);

            long rightRevenue = solve(positions, revenue, gap, b);

            long digital = (long) revenue[i] * boost;

            long total = leftRevenue + digital + rightRevenue;

            ans = Math.max(ans, total);
        }

        return ans;
    }
}
