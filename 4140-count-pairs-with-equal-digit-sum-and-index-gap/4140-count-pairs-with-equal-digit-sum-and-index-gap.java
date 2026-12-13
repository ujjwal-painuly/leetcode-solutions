class Solution {
    int helper(int x){
        int z=0;
        while(x>0){
            z+=x%10;
            x=x/10;
        }
        return z;
    }
    public long countPairs(int[] nums, int d) {
        int n=nums.length;
        Map<Integer,Integer> map=new HashMap<>();
        long ans=0;
        for(int i=d;i<n;i++){
            int z=helper(nums[i-d]);
            map.put(z,map.getOrDefault(z,0)+1);
            ans+=map.getOrDefault(helper(nums[i]),0);
        }
        return ans;
    }
}