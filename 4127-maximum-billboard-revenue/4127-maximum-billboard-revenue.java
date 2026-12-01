
class Solution {

    // Normal billboards ke liye right side DP
    long[] dpRight;

    // Normal billboards ke liye left side DP
    long[] dpLeft;

    // First index jahan nums[index] >= target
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

    // First index jahan nums[index] > target
    int upperBound(int[] nums, long target) {

        int lo = 0;
        int hi = nums.length;

        while (lo < hi) {

            int mid = lo + (hi - lo) / 2;

            if (nums[mid] > target) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }

    // Maximum normal revenue from index i onwards
    long solve(int[] nums, int[] cost, int gap,
               int i) {

        if (i >= nums.length) {
            return 0;
        }

        if (dpRight[i] != -1) {
            return dpRight[i];
        }

        // Option 1: Current city skip
        long skip = solve(nums, cost, gap, i + 1);

        // Option 2: Current city par normal billboard
        int j = lowerBound(nums, (long) nums[i] + gap);

        long take = cost[i] +
                    solve(nums, cost, gap, j);

        return dpRight[i] = Math.max(take, skip);
    }

    // Maximum normal revenue in first i cities
    long left(int[] nums, int[] cost, int gap, int i) {

        if (i <= 0) {
            return 0;
        }

        if (dpLeft[i] != -1) {
            return dpLeft[i];
        }

        // Last city skip
        long skip = left(nums, cost, gap, i - 1);

        // Last city select
        int p = upperBound(nums, (long) nums[i - 1] - gap);

        long take = cost[i - 1] +
                    left(nums, cost, gap, p);

        return dpLeft[i] = Math.max(take, skip);
    }

    public long maxRevenue(int[] positions, int[] revenue,
                           int gap, int boost) {

        int n = positions.length;

        dpRight = new long[n + 1];
        dpLeft = new long[n + 1];

        java.util.Arrays.fill(dpRight, -1);
        java.util.Arrays.fill(dpLeft, -1);

        // Case 1: No digital billboard
        long ans = solve(positions, revenue, gap, 0);

        // Case 2: Try every city as digital billboard
        for (int i = 0; i < n; i++) {

            // Valid normal billboards on left
            int a = upperBound(
                positions,
                (long) positions[i] - 2L * gap
            );

            // Valid normal billboards on right
            int b = lowerBound(
                positions,
                (long) positions[i] + 2L * gap
            );

            long leftRevenue = left(
                positions, revenue, gap, a
            );

            long rightRevenue = solve(
                positions, revenue, gap, b
            );

            long digitalRevenue = (long) revenue[i] * boost;

            long total = leftRevenue +
                         digitalRevenue +
                         rightRevenue;

            ans = Math.max(ans, total);
        }

        return ans;
    }
}
