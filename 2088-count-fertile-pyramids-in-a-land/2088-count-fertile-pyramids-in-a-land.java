class Solution {
    int solve2(int[][] nums,int i,int j,int[][] dp2){
        
        if(i<0  ||  j<0 ){
            return 0;
        }if(i>=nums.length  ||   j>=nums[0].length){
            return 0;
        }
        if(dp2[i][j]!=-1){
            return dp2[i][j]+1;
        }
          int down=0;
          int downleft=0;
          int downright=0; 
          if(nums[i][j]==1){  
       down=solve(nums,i-1,j+1,dp2);
       downright=solve(nums,i-1,j,dp2);
       downleft=solve(nums,i-1,j-1,dp2);
       }else{
        return   dp2[i][j]= 0;
       }
      int height=1+Math.min(down,Math.min(downleft,downright));
      dp2[i][j]=height-1;
     
      return height;
    }
    int solve(int[][] nums,int i,int j,int[][] dp){

        if(i<0  ||  j<0 ){
            return 0;
        }if(i>=nums.length  ||   j>=nums[0].length){
            return 0;
        }
          if(dp[i][j]!=-1){
            return dp[i][j]+1;
        }
          int down=0;
          int downleft=0;
          int downright=0; 
          if(nums[i][j]==1){  
       down=solve(nums,i+1,j,dp);
       downright=solve(nums,i+1,j+1,dp);
       downleft=solve(nums,i+1,j-1,dp);
       }else{
        return 0;
       }
      int height=1+Math.min(down,Math.min(downleft,downright));
      dp[i][j]=height-1;
     
      return height;

    }
    public int countPyramids(int[][] grid) {
       int n=grid.length;
       int m=grid[0].length;
       int[][] dp=new int[n][m];
          int[][] dp2=new int[n][m];
          for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
          }
           for(int i=0;i<n;i++){
            Arrays.fill(dp2[i],-1);
          }
        int downans=0;  
        int upans=0;   
     for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(grid[i][j]==1){
                solve(grid,i,j,dp);
                solve2(grid,i,j,dp2);
        downans += dp[i][j];
         upans += dp2[i][j];
            }
        }
     }
     return downans+upans;
    }
}