class Solution {
    boolean isprime(int diff,int n){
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
        int length=1;
        for(int i=0;i<n;i++){
            int count=1;
            int z=i;
            for(int j=i+1;j<n;j++){
                int diff=j-z;
                if(isprime(diff,n)){
                    count++;
                    z=j;
                }
            }
            length=Math.max(count,length);
        }
        return length;
    }
}