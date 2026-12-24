class Solution {
    public int garbageCollection(String[] garbage, int[] travel) {
        int n = garbage.length;
        int ans = 0;

        int[] prefix = new int[n];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + travel[i - 1];
        }

        int m = 0, p = 0, g = 0;

        for (int i = 0; i < n; i++) {
            ans += garbage[i].length();

            if (garbage[i].contains("M")) m = i;
            if (garbage[i].contains("P")) p = i;
            if (garbage[i].contains("G")) g = i;
        }

        ans += prefix[m] + prefix[p] + prefix[g];

        return ans;
    }
}