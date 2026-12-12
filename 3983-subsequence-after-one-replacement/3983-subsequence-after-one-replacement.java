class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        int[] right = new int[n];

        // left[i] = s[0..i-1] match hone ke baad pehla khaali index
        int j = 0;
        for (int i = 0; i < n; i++) {
            left[i] = j;
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            j++;   // fail hua to j > m ho jaata hai, aage ke sab left[] bade rahenge
        }

        // right[i] = s[i+1..] match hone ke baad aakhri khaali index
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            right[i] = j;
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            j--;   // fail hua to j < 0 ho jaata hai, aage ke sab right[] negative rahenge
        }

        for (int i = 0; i < n; i++) {
            if (left[i] <= right[i]) {
                return true;
            }
        }

        return false;
    }
}