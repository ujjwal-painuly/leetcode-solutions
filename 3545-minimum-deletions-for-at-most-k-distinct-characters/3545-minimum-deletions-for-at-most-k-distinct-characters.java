class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
       
        Map<Character, Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            if(!map.containsKey(s.charAt(i))){
                map.put(s.charAt(i),1);
            }else{
             map.put(s.charAt(i), map.get(s.charAt(i)) + 1);
            }
       }
       int count=0;
         ArrayList<Integer> list = new ArrayList<>(map.values());
       Collections.sort(list);
    
        while (list.size() > k) {
            count += list.get(0);
            list.remove(0);
        }
         return count;  

    }
}