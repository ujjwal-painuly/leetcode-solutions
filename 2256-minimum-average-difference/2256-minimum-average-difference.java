class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int ujjwal=Integer.MAX_VALUE;
        long[] prefix=new long[n];
        prefix[0]=nums[0];
        for(int i=1;i<n;i++){
          prefix[i]=nums[i]+prefix[i-1];      
             
        }
        if(prefix[n-1]==0){
            return 0;
        }
       
      long ans=Long.MAX_VALUE;
        for(int i=0;i<n;i++){
            
         long left=prefix[i]/(i+1);
             long right;
             if(i==n-1){
                right=0;
             }
          else   if(i!=0 && n-1-i>0){
           right=(prefix[n-1]-prefix[i])/(n-1-i);
             }else{
                if(n>1 && n-1-i>0){
                 right=(prefix[n-1]-prefix[i])/(n-1-i);  
                }else{
                    return 0;
                }
             }
            long avg=Math.abs(right-left);
         if(ans>avg){
         
            ans=avg;
               ujjwal=i;
         } else if(ans==avg){
              ujjwal=ujjwal;
         }
            

        }
        return ujjwal;

    }
}