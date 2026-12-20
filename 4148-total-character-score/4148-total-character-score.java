class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] ujjwal=new int[26];
        int[] count=new int[26];
        for(int i=0;i<chars.length();i++){
            ujjwal[chars.charAt(i)-'a']=limits[i];
        }
        int ans=0;
        for(int i=0;i<word.length();i++){
            int c=word.charAt(i)-'a';
            if(count[c]<ujjwal[c]){
                ans++;
                count[c]++;
            }
        }
        return ans;
    }
}