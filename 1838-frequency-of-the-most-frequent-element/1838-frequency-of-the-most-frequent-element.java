// class Solution {
//     public int maxFrequency(int[] nums, int k) {
//         Arrays.sort(nums);

//         int n = nums.length;
//         int i = 0;
//         int j = 0;
//         long sum = 0;
//         int length = 0;

//         while (j < n) {
//             sum += nums[j];

//             while ((long) nums[j] * (j - i + 1) - sum > k) {
//                 sum -= nums[i];
//                 i++;
//             }

//             length = Math.max(length, j - i + 1);
//             j++;
//         }

//         return length;
//     }
// }

class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);

        int n = nums.length;
        int i = 0;
        int j = 0;
        long length = 0;
        long z = 0;

        while (j < n) {

            if (j > 0) {
                z += (long)(nums[j] - nums[j - 1]) * (j - i);
            }

            while (z > k) {
                z -= (long) nums[j] - nums[i];
                i++;
            }

            length = Math.max(length, j - i + 1);

            j++;
        }

        return (int) length;
    }
}