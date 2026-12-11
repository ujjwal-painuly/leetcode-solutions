class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        // suf[i] = t mein wo index jahan se s[i..n-1] exact match hota hai (-1 = nahi hota)
        int[] suf = new int[n + 1];
        Arrays.fill(suf, -1);
        suf[n] = m;
        int j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) break;
            suf[i] = j--;
        }

        // ab tera hi forward greedy loop
        j = 0;
        for (int i = 0; i < n; i++) {
            // s[i] ko replace karna hai: t[j..suf[i+1]-1] mein koi ek jagah chahiye
            if (suf[i + 1] != -1 && j < suf[i + 1]) return true;

            // warna s[i] ko exactly match karo
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j == m) return false;
            j++;
        }
        return true; // bina replace ke hi match ho gaya
    }
}