class Solution {
    int[] dp;
    boolean[] ujjwal;
    boolean isprime(int i){
       return ujjwal[i];
        
        
    }
   void helper(int n){
        ujjwal=new boolean[Math.max(n,1)+1];
        Arrays.fill(ujjwal,true);
        ujjwal[0]=false;
        ujjwal[1]=false;

        for(int k=2;k*k<=n;k++){
            if(ujjwal[k]){
                for(int j=k*k;j<=n;j+=k){
                    ujjwal[j]=false;
                }
            }
        }
    }
    int solve(int[] nums,int i){
       // if(){
            //jab last idx per 
       // }
        if(dp[i]!=0){
            return dp[i];
        }
        int n=nums.length;
        int axxa=1;
        for(int j=i+1;j<n;j++){
            int diff=Math.abs(nums[i]-nums[j]);
            if(isprime(diff)==true){
                int ans=1+solve(nums,j);
                if(ans>axxa){
                 axxa=ans;   
                }
            }
        }
        return dp[i]= axxa;
    }
    public int longestGoodSubsequence(int[] nums) {
        int n=nums.length;
        int max=nums[0];
        int min=nums[0];
        for(int x:nums){
            max=Math.max(max,x);
            min=Math.min(min,x);
        }
        helper(max-min);
        int ans=1;
        dp=new int[nums.length];
        for(int i=0;i<n;i++){
            int res=solve(nums,i);
            if(res>ans){
                ans=res;
            }
        }
        return ans;
    }
}