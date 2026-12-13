class Solution {
    int helper(int x) {
        int z = 0;
        while (x > 0) {
            z += x % 10;
            x = x / 10;
        }
        return z;
    }

    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        long ans = 0;

        for (int i = 0; i + d < n; i++) {

            int z = helper(nums[i]);

            if (map.containsKey(z)) {
                map.put(z, map.get(z) + 1);
            } else {
                map.put(z, 1);
            }

            int curr = helper(nums[i + d]);

            if (map.containsKey(curr)) {
                ans += map.get(curr);
            }
        }

        return ans;
    }
}