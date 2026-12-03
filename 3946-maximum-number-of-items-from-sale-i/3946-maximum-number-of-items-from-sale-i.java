class Solution {
    int solve(int[][] nums,int b,int i,int[] cop,boolean[] visit,int[][][] dp,boolean flag){
         if(b==0){
            return 0;
         }
         if(i==nums.length){
            return 0;
         }
         int state;
         if(flag==true){
            state=1;

         }else{
            state=0;
         }
         if(dp[i][b][state]!=-1){
            return dp[i][b][state];
         }
    
      
           int take=0;
           int skip=0;
         
           if(nums[i][1]<=b){
            if(!visit[i]){
                visit[i]=true;
                flag=true;
            take=cop[i]+1+solve(nums,b-nums[i][1],i,cop,visit,dp,flag);
               visit[i]=false;
               flag=false;
            }
           
              else{
                   take=1+solve(nums,b-nums[i][1],i,cop,visit,dp,flag); 
            }
            
           }

           
         
            skip=solve(nums,b,i+1,cop,visit,dp,false);  

           return dp[i][b][state]= Math.max(take,skip); 
        
     
    }
    public int maximumSaleItems(int[][] items, int budget) {
        int n=items.length;
        int[] cop=new int[n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i!=j){
                    if(items[j][0]%items[i][0]==0){
                     cop[i]++;
                    }
                }
            }
        }
        boolean[] visit=new boolean[n];
        int[][][] dp=new int[n+1][budget+1][2];
       for(int i=0;i<=n;i++){
        for(int j=0;j<budget+1;j++){
        Arrays.fill(dp[i][j],-1);
        }
       }
        return solve(items,budget,0,cop,visit,dp,false);
    }
}