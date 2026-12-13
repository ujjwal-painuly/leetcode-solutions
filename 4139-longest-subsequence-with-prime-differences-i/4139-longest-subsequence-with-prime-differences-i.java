class Solution {
    boolean prime(int diff){
        if(diff<=1){
            return false;
        }
        for(int i=2;i*i<=diff;i++){
            if(diff%i==0){
                return false;
            }
        }
        return true;
    }
    public int longestGoodSubsequence(int[] nums) {
       int n=nums.length;
       int length=0;
        for(int i=0;i<n;i++){
            int ans=1;
            int newi=i;
            for(int j=i+1;j<n;j++){
                int diff=j-newi;
               if(prime(diff)){
               ans++;
               newi=j;
               
               }
              
            }
              length=Math.max(length,ans);
           
        }
          return length;
    }
}