
class Solution {

    static final long MOD1 = 1000000007L;
    static final long MOD2 = 1000000009L;
    static final long BASE = 100003L;

    boolean solve(int[] nums, int length) {

        HashMap<Long, Integer> map = new HashMap<>();

        int n = nums.length;

        long pow1 = 1;
        long pow2 = 1;

        // BASE^(length-1)
        for (int k = 1; k < length; k++) {
            pow1 = (pow1 * BASE) % MOD1;
            pow2 = (pow2 * BASE) % MOD2;
        }

        long h1 = 0;
        long h2 = 0;

        int i = 0;

        for (int j = 0; j < n; j++) {

            long val = nums[j];

            h1 = (h1 * BASE + val) % MOD1;
            h2 = (h2 * BASE + val) % MOD2;

            if (j - i + 1 == length) {

                // Combine both hashes
                long key = h1 * MOD2 + h2;

                map.put(key, map.getOrDefault(key, 0) + 1);

                // Remove first element's contribution
                long remove1 = (nums[i] * pow1) % MOD1;
                long remove2 = (nums[i] * pow2) % MOD2;

                h1 = (h1 - remove1 + MOD1) % MOD1;
                h2 = (h2 - remove2 + MOD2) % MOD2;

                i++;
            }
        }

        for (int freq : map.values()) {
            if (freq == 1) {
                return true;
            }
        }

        return false;
    }

    int helper(int[] nums, int low, int high) {

        int ans = high;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (solve(nums, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public int smallestUniqueSubarray(int[] nums) {

        int n = nums.length;

        return helper(nums, 1, n);
    }
}
