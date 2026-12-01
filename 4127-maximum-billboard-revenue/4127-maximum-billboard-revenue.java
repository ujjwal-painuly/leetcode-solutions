
class Solution {

    int lowerBound(int[] nums, long target, int low) {

        int high = nums.length;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] >= target) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    int upperBound(int[] nums, long target, int low) {

        int high = nums.length;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] > target) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    public long maxRevenue(int[] positions, int[] revenue,
                           int gap, int boost) {

        int n = positions.length;

        long[] dpRight = new long[n + 1];
        long[] dpLeft = new long[n + 1];

        // 1. Right DP: i se n-1 tak
        for (int i = n - 1; i >= 0; i--) {

            int next = lowerBound(
                positions, (long) positions[i] + gap, i + 1
            );

            long take = revenue[i] + dpRight[next];

            long skip = dpRight[i + 1];

            dpRight[i] = Math.max(take, skip);
        }

        // 2. Left DP: first i cities
        for (int i = 1; i <= n; i++) {

            int previous = upperBound(
                positions, (long) positions[i - 1] - gap, 0
            );

            long take = revenue[i - 1] + dpLeft[previous];

            long skip = dpLeft[i - 1];

            dpLeft[i] = Math.max(take, skip);
        }

        // 3. No digital billboard
        long ans = dpRight[0];

        // 4. Try each city as digital billboard
        for (int i = 0; i < n; i++) {

            int leftEnd = upperBound(
                positions,
                (long) positions[i] - 2L * gap, 0
            );

            int rightStart = lowerBound(
                positions,
                (long) positions[i] + 2L * gap,
                i + 1
            );

            long leftRevenue = dpLeft[leftEnd];

            long rightRevenue = dpRight[rightStart];

            long digital = (long) revenue[i] * boost;

            long total = leftRevenue + digital + rightRevenue;

            ans = Math.max(ans, total);
        }

        return ans;
    }
}
