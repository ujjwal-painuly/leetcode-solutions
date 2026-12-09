class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
    
   int n=s.length();
       Map<Character, Set<Character>> ujjwal = new HashMap<>();
          
          for(int i=0;i<mappings.length;i++){
            char a=mappings[i][0];
            char b=mappings[i][1];
        
            if (ujjwal.containsKey(a)) {
    ujjwal.get(a).add(b);
} else {
    Set<Character> set = new HashSet<>();
    set.add(b);
    ujjwal.put(a, set);
}
          
           

          }

          // sliding window
          int i=0;
          int j=0;
          while(j<n &&  i+sub.length()<=n){
             
          while(j<i+sub.length() &&  ( s.charAt(j)==sub.charAt(j-i) 
          ||   ujjwal.containsKey(sub.charAt(j-i)) && ujjwal.get(sub.charAt(j-i)).contains(s.charAt(j)))) {
            j++;

          }  
          if(j==i+sub.length()){
            return true;
          }else{
            i++;
            j=i;
          }

              
           

          }

     return false;

    }
}