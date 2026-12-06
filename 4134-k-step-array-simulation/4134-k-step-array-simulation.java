class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length;
        for(int i=0;i<k;i++){
            int[] u=nums.clone();
            for(int j=0;j<n;j++){
                if(j>0 && nums[j]>nums[j-1]){
                    u[j]=u[j]+1;
                }
                if(j<n-1  &&  nums[j]<=nums[j+1]){
                    u[j]=u[j]-1;
                }
            }
            nums=u;
           
        }
        return nums;
    }
}