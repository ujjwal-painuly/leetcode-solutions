class Solution {
    public int countSubarrays(int[] nums) {
        int n=nums.length;
        int ans=0;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
            if(set.contains(nums[i])){
                 ans++; 
            }else{
                set.add(nums[i]);
            }
        }
        return ans;
    }
}