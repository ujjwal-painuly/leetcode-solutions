class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=op.length;
        for(int i=0;i<nums.length;i++){
            int x=i;
            int y=nums[i];
         
                map.put(y,x);
            
        }
        for(int i=0;i<op.length;i++){
              int a=op[i][0];
              int b=op[i][1];
              if(map.containsKey(a)){
            //    if(map.get(a)>0  &&  map.get(a)<nums.length){
                 nums[map.get(a)]=b;
             //   }
             
             
                 if(!map.containsKey(b)){
                    map.put(b,map.get(a));
                 }else{
                      map.put(b,map.get(a));
                 }
              }

        }
        return nums;
    }
}