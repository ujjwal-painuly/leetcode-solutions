class Solution {
    public int reductionOperations(int[] nums) {
       int n=nums.length;
       Arrays.sort(nums);
       int count=0;
       for(int i=n-1;i>=1;i--){
        if(nums[i]!=nums[i-1]){
           count+=1+n-1-i;
        }
       } 
       return count;
    }
}