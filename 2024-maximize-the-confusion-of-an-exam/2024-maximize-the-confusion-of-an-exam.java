class Solution {
    public int maxConsecutiveAnswers(String s, int k) {
        int n=s.length();
        int i=0;
        int j=0;
        int t=0;
        int f=0;
        int ans=0;
        while(j<n){
          if(s.charAt(j)=='T'){
            t++;
          }else{
            f++;
          }

         if(j-i+1-Math.max(t,f)<=k){
            ans=Math.max(ans,j-i+1);
          

         }while(j-i+1-Math.max(t,f)>k){
            if(s.charAt(i)=='T'){
                t--;
            }else{
                f--;
            }
            i++;
         }
      j++;
        
        }
        return ans;
    }
}