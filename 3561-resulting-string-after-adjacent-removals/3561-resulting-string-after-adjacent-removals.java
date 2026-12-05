class Solution {
    public String resultingString(String s) {
        int n=s.length();
     Stack<Character> st = new Stack<>();
        for(int i=0;i<n;i++){
            if(!st.isEmpty()){
                int top=st.peek()-'a';
                int cur=s.charAt(i)-'a';
                if((top+1)%26==cur  ||   (cur+1)%26==top){
                    st.pop();
                }else{
                    st.push(s.charAt(i));
                }
            }else{
                st.push(s.charAt(i));
            }
        }
      
         while(!st.isEmpty()){
        int first=st.peek()-'a';
        int last=st.get(0)-'a';
        if((first+1)%26==last  &&  ( last+1)%26==first){
               st.pop();
               st.remove(0);
        
         }
         else{
            break;
         }
         }
         StringBuilder ans = new StringBuilder();

        for (int i = 0; i < st.size(); i++) {
            ans.append(st.get(i));
        }

        return ans.toString();
    }
}