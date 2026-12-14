class Solution {
    public long getDescentPeriods(int[] nums) {
        int n=nums.length;
        
         int j=1;
         long ans=0;
          int count=1;
         while(j<n){
           
          while(j<n  &&  (nums[j-1]-nums[j])==1){
             count++;
            j++;
             ans+=count;
          }
          count=1;
        
             if (j < n) {
                ans++;
                j++;
            }
          
         }
         return ans+1;
    }
}