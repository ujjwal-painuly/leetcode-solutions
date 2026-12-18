import java.util.*;

class Solution {
    int left(int[] nums,int i,int d,int[] dp){
        if(i<0){
            return 0;
        }
        int ans=1;
        if(i>=1){
            int y=nums[i];
            int x=nums[i-1];
            if((y-x)==d){
                if(dp[i]!=-1){
                    return dp[i];
                }
                ans=1+left(nums,i-1,d,dp);
                dp[i]=ans;
            }
        }
        return ans;
    }

    int right(int[] nums,int i,int d,int[] dp){
        if(i<0){
            return 0;
        }
        int ans=1;
        if(i+1<nums.length){
            int y=nums[i];
            int x=nums[i+1];
            if((x-y)==d){
                if(dp[i]!=-1){
                    return dp[i];
                }
                ans=1+right(nums,i+1,d,dp);
                dp[i]=ans;
            }
        }
        return ans;
    }

    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        if(n<=2) return n;
        int ans=2;

        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        int[] dp2=new int[n];
        Arrays.fill(dp2,-1);

        for(int i=0;i<n;i++){
            if(i>=2){
                int d=nums[i-1]-nums[i-2];
                ans=Math.max(ans,left(nums,i-1,d,dp)+1);
            }
            if(i+2<n){
                int d=nums[i+2]-nums[i+1];
                ans=Math.max(ans,right(nums,i+1,d,dp2)+1);
            }
            if(i>=1 && i+1<n){
                int diff=nums[i+1]-nums[i-1];
                if(diff%2==0){
                    int d=diff/2;
                    int l=left(nums,i-1,d,dp);
                    int r=right(nums,i+1,d,dp2);
                    ans=Math.max(ans,l+1+r);
                }
            }
        }
        return ans;
    }
}