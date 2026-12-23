class Solution {
   long solve(int[] nums, int[] cost,
               long[] prefixcost, long[] prefix,
               int k, int i, long[] dp) {

        int n = nums.length;

        if (i == n) return 0;

        if (dp[i] != -1) return dp[i];

        long ans = Long.MAX_VALUE;

     long costBeforeStart;

if (i > 0) {
    costBeforeStart = prefixcost[i - 1];
} else {
    costBeforeStart = 0;
}

        long remainingCostSum = prefixcost[n-1] - costBeforeStart;

        for (int j = i; j < n; j++) {

            long subarrayCostSum = prefixcost[j] - costBeforeStart;

            long currCost = prefix[j] * subarrayCostSum
                          + (long) k * remainingCostSum;

            long total = currCost +
                         solve(nums, cost, prefixcost, prefix,
                               k, j+1, dp);

            ans = Math.min(ans, total);
        }

        return dp[i] = ans;
    }
    public long minimumCost(int[] nums, int[] cost, int k) { 
      int n=nums.length;
    long[] dp=new long[n];
 //   for(int i=0;i<n;i++){
    
            Arrays.fill(dp,-1);
       
 //   }
      long[] prefixcost=new long[n];
      long[] prefix=new long[n];
      prefix[0]=nums[0];
      for(int i=1;i<nums.length;i++){
        prefix[i]=prefix[i-1]+nums[i];
      }
        prefixcost[0]=cost[0];
         for(int i=1;i<nums.length;i++){
        prefixcost[i]=prefixcost[i-1]+cost[i];
      }


     return solve(nums,cost,prefixcost,prefix,k,0,dp);
      
    }
}