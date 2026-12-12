class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[] pref = new int[n];
        int[] suff = new int[n];

        // Step 1: Calculate prefix positions
        int j = 0;

        for (int i = 0; i < n; i++) {

            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            pref[i] = j;

            if (j < m) {
                j++;
            }
        }

        // Step 2: Calculate suffix positions
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {

            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            suff[i] = j;

            if (j >= 0) {
                j--;
            }
        }

        // Step 3: Try every possible replacement index
        for (int i = 0; i < n; i++) {

            int left = (i == 0) ? -1 : pref[i - 1];

            int right = (i == n - 1) ? m : suff[i + 1];

            if (right - left >= 2) {
                return true;
            }
        }

        return false;
    }
}