class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int j=0;
        int i=0;
        int length=1;
        int prevlength=0;
        int ans=0;
        while(i<n){
         j=i;
        while(j+1<n  &&  nums[j]<=nums[j+1]){
            j++;


        }
            length=j-i+1;
    
        ans=Math.max(ans,Math.min(n,length+1));
        
        

     
            if (prevlength > 0) {
                boolean first = (i < 2) || nums[i - 2] <= nums[i];
                boolean second = (i + 1 >= n) || nums[i - 1] <= nums[i + 1];
                if (first || second) {
                    ans = Math.max(ans, prevlength + length);
                }
            }
           prevlength=length;
           i=j+1;
         
          
        }
        return ans;
    }
}