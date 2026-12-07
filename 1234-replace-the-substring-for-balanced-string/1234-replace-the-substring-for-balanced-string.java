class Solution {
    public int balancedString(String s) {

        int n = s.length();
        int i = 0;
        int j = 0;

        int ans = Integer.MAX_VALUE;
        int target = n / 4;

        int[] freq = new int[128];

        for (int x = 0; x < n; x++) {
            freq[s.charAt(x)]++;
        }

        while (j < n) {

            freq[s.charAt(j)]--;
            j++;

            while (i < n &&
                   freq['Q'] <= target &&
                   freq['W'] <= target &&
                   freq['E'] <= target &&
                   freq['R'] <= target) {

                ans = Math.min(ans, j - i);

                freq[s.charAt(i)]++;
                i++;
            }
        }

        return ans;
    }
}