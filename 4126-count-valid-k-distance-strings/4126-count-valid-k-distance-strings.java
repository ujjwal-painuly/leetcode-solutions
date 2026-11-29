class Solution {
    long mod=1000000007;
    long helper(long a,long b){
        long ans=1;
        while(b>0){
            if(b%2==1){
                ans=(ans*a)%mod;
            }
            a=(a*a)%mod;
            b=b/2;
        }
        return ans;
    }
    public int countValidStrings(int n, int k) {
        long ans=(long)(helper(26,k)*helper(25,n-k))%mod;
        return (int)ans;
    }
}