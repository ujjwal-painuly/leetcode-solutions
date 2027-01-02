class Solution {
    public int minLights(int[] nums) {
        int n = nums.length;
        int[] diff = new int[n + 1];

      
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                int l = Math.max(0, i - nums[i]);
                int r = Math.min(n - 1, i + nums[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int ans = 0, sum = 0;

        for (int i = 0; i < n; i++) {
            sum += diff[i];

            if (sum == 0) {
                ans++;

    
                int r = Math.min(n - 1, i + 2);

                diff[i]++;
                diff[r + 1]=diff[r+1]-1;
                
                sum++;
            }
        }

        return ans;
    }
}
