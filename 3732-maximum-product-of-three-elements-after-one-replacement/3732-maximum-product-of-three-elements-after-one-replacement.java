class Solution {
    public long maxProduct(int[] nums) {
      long firstabs=Long.MIN_VALUE;
      long secondabs=Long.MIN_VALUE;
      int n=nums.length;
      long first=Integer.MIN_VALUE;
      long second=Integer.MIN_VALUE;
      boolean[] visit=new boolean[nums.length];
      for(int i=0;i<n;i++){
     long x = Math.abs((long) nums[i]);
         if(firstabs<=x){
            visit[i]=true;
             second=first;
              secondabs=firstabs;
            first=nums[i];
            firstabs=x;
            

           
         }
         
       else  if(x>=secondabs  ){
           // visit[i]=true;
             second=nums[i];
             secondabs=x;

         }

      }  
      long ans=first*second;
      if(ans<0){
         ans*= -100000L;
      }else{
          ans*= 100000L;
      }
      return ans;
    }
}