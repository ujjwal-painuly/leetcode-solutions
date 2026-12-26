class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> nums) {
         List<Integer> ans=new ArrayList<>();
       //  Collections.sort(nums);
         int n=nums.size();
         Map<Integer,Integer> map=new HashMap<>();
         for(int i=0;i<n;i++){
               if(map.containsKey(nums.get(i))){
                map.put(nums.get(i),map.get(nums.get(i))+1);
               }else{
                map.put(nums.get(i),1);
               }
          }
          ArrayList<Integer> arr=new ArrayList<>(map.keySet());
          for(int i=0;i<arr.size();i++){
               int key = arr.get(i);
               if(map.get(key)%2!=0){
                ans.add(key);
               }
          }
            Collections.sort(ans);
          return ans;

    }
}