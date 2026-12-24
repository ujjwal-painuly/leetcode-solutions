class Solution {
    public long putMarbles(int[] weights, int k) {
        
        int n = weights.length;
        long[] arr = new long[n - 1];

       
        for (int i = 0; i < n - 1; i++) {
            arr[i] = (long) weights[i] + weights[i + 1];
        }

       
        Arrays.sort(arr);

        long min = 0;
        long max = 0;

        for (int i = 0; i < k - 1; i++) {
            min += arr[i];
            max += arr[n - 2 - i];
        }

        return max - min;
    }
}