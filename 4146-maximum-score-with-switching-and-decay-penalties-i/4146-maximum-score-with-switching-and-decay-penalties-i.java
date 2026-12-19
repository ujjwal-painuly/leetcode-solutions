class Solution {
    long solve(int i,int prev,int k,int n,int[][] nums,int[][] cost,int[] d,long[][][] dp ){

     if(i==n){
         return 0;
     }
        if(dp[i][prev][k]!=Long.MIN_VALUE){
            return dp[i][prev][k];
        }
        long ans=Long.MIN_VALUE;
        for(int j=0;j<3;j++){
            long score=nums[i][j];
            if(j==prev){
                score-=(long)d[j]*k;
                score+=solve(i+1,j,k+1,n,nums,cost,d,dp);
            }else{
                score-=cost[prev][j];
                score+=solve(i+1,j,1,n,nums,cost,d,dp);
            }
            ans=Math.max(ans,score);
        }
        return  dp[i][prev][k]=ans;
        
    }
    public long maxScore(int[][] events, int[][] t, int[] decay) {
        int n=events.length;
        long[][][] dp=new long[n+1][3][n+2];
        for(int i=0;i<=n;i++){
            for(int j=0;j<3;j++){
                for(int k=0;k<=n+1;k++){
                    dp[i][j][k]=Long.MIN_VALUE;
                }
            }
        }
        long ans=Long.MIN_VALUE;
        for(int i=0;i<3;i++){
            long score=events[0][i]+solve(1,i,1,n,events,t,decay,dp);
            ans=Math.max(ans,score);
        }
        return ans;
    }
}