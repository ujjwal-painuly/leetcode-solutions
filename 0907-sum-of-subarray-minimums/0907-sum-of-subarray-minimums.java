class Solution {
    public int sumSubarrayMins(int[] nums) {
        int n=nums.length;
        int[] left=new int[n];
        int[] right=new int[n];
        Arrays.fill(left,-1);
        Arrays.fill(right,-1);
         Stack<Integer> st=new Stack<>();
           // next minimum element
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty()  &&   nums[st.peek()]>nums[i]){
                  st.pop();
            }
         if(st.isEmpty()){
            right[i]= -1;  
            }else{
              right[i]= st.peek();  
            }
          st.push(i);

        }
        st.clear();
         // prev minimum element
            for(int i=0;i<n;i++){
            while(!st.isEmpty()  &&   nums[st.peek()]>=nums[i]){
                  st.pop();
            }
            if(st.isEmpty()){
            left[i]= -1;  
            }else{
                 left[i]= st.peek();  
            }
          st.push(i);

        }
        long count=0;
          int mod = 1000000007;
        for(int i=0;i<n;i++){

            int leftpoint;
            int rightpoint;
            if(left[i] == -1) {
        leftpoint = i + 1;
    }
    else {
        leftpoint = i - left[i];
    }

    if(right[i] == -1) {
        rightpoint = n - i;
    }
    else {
        rightpoint = right[i] - i;
    }
         
            count = (count +  (long) leftpoint * rightpoint * nums[i]) % mod;
           
        }


      

   return (int)count;
        
    }
}