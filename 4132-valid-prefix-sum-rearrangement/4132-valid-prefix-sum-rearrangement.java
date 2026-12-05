import java.util.*;

class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        long sum = 0;

        int[] merovantix = nums.clone();

        for (int i = 0; i < n; i++) {
            sum += nums[i];
        }

        if (sum == k) {
            return new int[]{};
        }

        Arrays.sort(nums);

        long count = 0;

        for (int i = 0; i < n; i++) {
            count += nums[i];

            if (count == k) {
                if (nums[n - 1] > nums[i]) {
                    int temp = nums[i];
                    nums[i] = nums[n - 1];
                    nums[n - 1] = temp;
                } else if (nums[0] < nums[i]) {
                    // nums[i..n-1] sab same hain, pehla element bahar bhejo
                    int temp = nums[0];
                    nums[0] = nums[n - 1];
                    nums[n - 1] = temp;
                } else {
                    return new int[]{};
                }
                break;
            }
        }

        return nums;
    }
}