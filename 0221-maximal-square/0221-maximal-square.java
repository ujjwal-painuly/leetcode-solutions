// class Solution {
//     public int maximalSquare(char[][] matrix) {     
//        int[][]  dp=new int[matrix.length+1][matrix[0].length+1];
//             int n=matrix.length;
//               int m=matrix[0].length;
//        int maxlength=0;
//         for(int i=n-1;i>=0;i--){
//             for(int j=m-1;j>=0;j--){
//                 if(matrix[i][j]=='1'  ){
//                dp[i][j]=1+Math.min(dp[i+1][j],Math.min(dp[i+1][j+1],dp[i][j+1]));
                
//                 }
//                    maxlength=Math.max(maxlength,dp[i][j]);
            
//             }
//         }
//         return maxlength*maxlength;
//     }
// }

class Solution {
    int[][] dp;
    int helper(char[][] matrix,int i,int j,int[][] dp){
        if(i>=matrix.length  ||  j>=matrix[0].length){
            return 0;
        }
        if(matrix[i][j]=='0'){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int down=0;
        int right=0;
        int dio=0;
        if(matrix[i][j]=='1'){
         down=helper(matrix,i+1,j,dp);
         right=helper(matrix,i,j+1,dp);
         dio=helper(matrix,i+1,j+1,dp);
        }
        return dp[i][j]= (matrix[i][j] - '0')+Math.min(down,Math.min(right,dio));


    }
    public int maximalSquare(char[][] matrix) {
        int res=0;
        dp=new int[matrix.length][matrix[0].length];
        for(int i=0;i<matrix.length;i++){
            Arrays.fill(dp[i],-1);
        }
      for(int i=0;i<matrix.length;i++){
        for(int j=0;j<matrix[0].length;j++){
        res=Math.max(res, helper(matrix,i,j,dp));
        }
      }
      return res*res;
    }
}