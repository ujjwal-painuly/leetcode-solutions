class Solution {
    int solve(String s1,String s2,int i,int j,int diff,int[][][] dp){

        if(diff==0 && s1.length()==i && s2.length()==j){
            return 1;
        }
        if(dp[i][j][diff+1000]!=-1){
            return dp[i][j][diff+1000];
        }

        int ans=0;

        if(diff==0 && i<s1.length() && j<s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))){
            if(s1.charAt(i)==s2.charAt(j)){
                ans=solve(s1,s2,i+1,j+1,diff,dp);
            }
        }
        else if(i<s1.length() && Character.isDigit(s1.charAt(i))){
            int num=0;
            for(int k=i;k<s1.length() && Character.isDigit(s1.charAt(k));k++){
                num=num*10+(s1.charAt(k)-'0');
                if(solve(s1,s2,k+1,j,diff+num,dp)==1) ans=1;
            }
        }
        else if(j<s2.length() && Character.isDigit(s2.charAt(j))){
            int num=0;
            for(int k=j;k<s2.length() && Character.isDigit(s2.charAt(k));k++){
                num=num*10+(s2.charAt(k)-'0');
                if(solve(s1,s2,i,k+1,diff-num,dp)==1) ans=1;
            }
        }
        else if(diff>0 && j<s2.length()){
            ans=solve(s1,s2,i,j+1,diff-1,dp);
        }
        else if(diff<0 && i<s1.length()){
            ans=solve(s1,s2,i+1,j,diff+1,dp);
        }

        dp[i][j][diff+1000]=ans;
        return ans;
    }

    public boolean possiblyEquals(String s1, String s2) {
        int[][][] dp=new int[s1.length()+1][s2.length()+1][2000];
        for(int i=0;i<=s1.length();i++){
            for(int j=0;j<=s2.length();j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return solve(s1,s2,0,0,0,dp)==1;
    }
}