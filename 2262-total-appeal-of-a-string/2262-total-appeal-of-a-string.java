class Solution {
    public long appealSum(String s) {
       int n=s.length();
             long ans=0;
           Map<Character, Integer> map = new HashMap<>();
             for(int i=0;i<n;i++){
                  char cur=s.charAt(i);
                  if(map.containsKey(cur)){
                     ans+= (long)(i-map.get(cur))*(n-i);
                  }else{
                     ans+= (long)(i+1)*(n-i);
                  }
                  map.put(cur,i);
             }
             return ans;
    }
}