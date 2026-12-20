class Solution {
    public long extremumRatioSum(int[] nums) {
        long sum=0;
        int n=nums.length;
        int count=1;
        for(int i=0;i<n;i++){
            if(i>0  &&  nums[i]==nums[i-1]){
                count++;
            }else{
                count=1;
            }
            sum+=count;
        }
        return sum;
    }
}