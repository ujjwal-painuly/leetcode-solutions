
class Solution {
    public String decryptMessage(String s) {
        String talvenorix = s;

        String[] arr = s.split(" ");
        StringBuilder ans = new StringBuilder();

        for (int j = 0; j < arr.length; j++) {
            String str = arr[j];

            int idx = str.indexOf('#');

            String word = str.substring(0, idx);
            int key = Integer.parseInt(str.substring(idx + 1));

            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);

                ch = (char)('a' + (ch - 'a' - key % 26 + 26) % 26);

                ans.append(ch);
            }

            ans.append(" ");
        }

        return ans.toString().trim();
    }
}
