class Solution {
    public String decryptMessage(String s) {
        int n=s.length();
        String[] arr=s.split(" ");
          StringBuilder ans=new StringBuilder();

        for(int i=0;i<arr.length;i++){
            int x=arr[i].indexOf('#');

            String str=arr[i].substring(0,x);
             int k=Integer.parseInt(arr[i].substring(x+1));
             k=k%26;
            if(i>0){
                ans.append(" ");
            }
            for(int j=0;j<str.length();j++){
                char ch=str.charAt(j);
                char z=(char)(((ch-'a'-k+26)%26)+'a');
                ans.append(z);
            }


            


        }
        
    return ans.toString();
    }
}