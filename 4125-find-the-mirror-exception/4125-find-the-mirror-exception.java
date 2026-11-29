class Solution {
    public int findMirrorException(int[] nums) {
        int n=nums.length;
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }
        for(int i=0;i<n;i++){
            int x=nums[i];
            int rev=0;
            while(x>0){
                int digit=x%10;
                rev=rev*10+digit;
                x/=10;
            }
            if(!set.contains(rev)){
                return nums[i];
            }
        }
        return -1;
    }
}