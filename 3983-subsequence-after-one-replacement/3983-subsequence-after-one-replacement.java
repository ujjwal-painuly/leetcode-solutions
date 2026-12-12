
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] pref = new int[n + 1];
        int[] suff = new int[n + 1];

        // Prefix: earliest position after matching first i chars
        pref[0] = 0;
        int j = 0;

        for (int i = 1; i <= n; i++) {
            while (j < m && s.charAt(i - 1) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                pref[i] = m + 1;
            } else {
                pref[i] = j+1;
            }
            j++;
        }

        // Suffix: latest position where suffix starting at i can match
        suff[n] = m;
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) {
                suff[i] = -1;
            } else {
                suff[i] = j--;
            }
        }

        // Try every possible replacement index
        for (int i = 0; i < n; i++) {
            if (pref[i] < suff[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
