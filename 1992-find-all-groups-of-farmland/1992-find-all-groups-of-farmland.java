class Solution {
    void solve(int[][] nums,int i,int j,boolean[][]  visit){
        visit[i][j]=true;
          int n=nums.length;
              int m=nums[0].length;
        // cheak up
        if(i-1>=0 && nums[i-1][j]==1 && !visit[i-1][j]){
            solve(nums,i-1,j,visit);
        }
        //cheak down
        if(i+1<n  && nums[i+1][j]==1 &&  !visit[i+1][j]){
             solve(nums,i+1,j,visit);  
        }
        //cheak left
         if(j-1>=0 && nums[i][j-1]==1 &&  !visit[i][j-1]){
                 solve(nums,i,j-1,visit);  
         }

         // cheak right
           if(j+1<m  && nums[i][j+1]==1 &&  !visit[i][j+1]){
                 solve(nums,i,j+1,visit);  
         }
    }

    void dfs(int[][] nums,int startI,int startJ,boolean[][] visit,int[][] ans,int i,int j,int k){
              visit[i][j]=true;
              int n=nums.length;
              int m=nums[0].length;

                if(startI==i  &&  startJ==j){
                    ans[k][0]=startI;
                    ans[k][1]=startJ;
                     ans[k][2] = startI;
                     ans[k][3] = startJ;
                } else{
                   ans[k][2] = Math.max(ans[k][2], i);
                   ans[k][3] = Math.max(ans[k][3], j);
                }
                
               // cheak up
        if(i-1>=0 &&  nums[i-1][j]==1  && !visit[i-1][j]){
            dfs(nums,startI,startJ,visit,ans,i-1,j,k);
        }
        //cheak down
        if(i+1<n  && nums[i+1][j]==1 &&  !visit[i+1][j]){
             dfs(nums,i,j,visit,ans,i+1,j,k);  
        }
        //cheak left
         if(j-1>=0   && nums[i][j-1]==1 &&  !visit[i][j-1]){
                 dfs(nums,i,j,visit,ans,i,j-1,k);  
         }

         // cheak right
           if(j+1<m  &&  nums[i][j+1]==1  &&  !visit[i][j+1]){
                 dfs(nums,i,j,visit,ans,i,j+1,k);  
         }
         

    }
    public int[][] findFarmland(int[][] land) {
       int n=land.length;
       int m=land[0].length;
       int row=0;
       boolean[][] visit=new boolean[n][m];
     
       for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(land[i][j]==1 &&  !visit[i][j]){
              solve(land,i,j,visit);
              row++;



            }
        }
       } 
    for (int i = 0; i < n; i++) {
    Arrays.fill(visit[i], false);
}
     int k=0;
       int[][] ans=new int[row][4];
       for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
       
            if(land[i][j]==1  &&   visit[i][j]==false){
            
                dfs(land,i,j,visit,ans,i,j,k);
                k++;

            }
        }

       }
       return ans;
    }
}