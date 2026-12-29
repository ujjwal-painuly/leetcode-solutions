class Solution {
    public int candy(int[] r) {
        int n = r.length;
        int[] candy = new int[n];

        // Step 1: Give everyone 1 candy
        for (int i = 0; i < n; i++) {
            candy[i] = 1;
        }

        // Step 2: Left to Right
        for (int i = 1; i < n; i++) {
            if (r[i] > r[i - 1]) {
                candy[i] = candy[i - 1] + 1;
            }
        }

        // Step 3: Right to Left
        for (int i = n - 2; i >= 0; i--) {
            if (r[i] > r[i + 1]) {
                candy[i] = Math.max(candy[i], candy[i + 1] + 1);
            }
        }

        // Step 4: Calculate total
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += candy[i];
        }

        return sum;
    }
}
