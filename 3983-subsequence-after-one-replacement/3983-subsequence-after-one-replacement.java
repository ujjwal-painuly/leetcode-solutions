class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        // suffix[i] = t mein wo sabse bada index jahan se s[i..n-1] exact match ho sakta hai
        // -1 matlab match possible nahi
        int[] suffix = new int[n + 1];
        for (int i = 0; i <= n; i++) suffix[i] = -1;
        suffix[n] = m;

        int j = m - 1;

        for (int i = n - 1; i >= 0; i--) {

            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;                       // t ke characters skip karo
            }

            if (j < 0) break;              // aage ke liye match possible nahi

            suffix[i] = j;
            j--;
        }

        j = 0;

        for (int i = 0; i < n; i++) {

            // s[i] ko replace karo: t[j .. suffix[i+1]-1] mein koi ek jagah chahiye,
            // aur s[i+1..] ka exact match uske baad ho sakta ho
            if (suffix[i + 1] != -1 && j < suffix[i + 1]) {
                return true;
            }

            // warna s[i] ko exactly match karo
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) return false;      // exact match nahi mila, aur replace pehle hi try ho chuka
            j++;
        }

        return true;   // bina replace ke hi poora s match ho gaya
    }
}