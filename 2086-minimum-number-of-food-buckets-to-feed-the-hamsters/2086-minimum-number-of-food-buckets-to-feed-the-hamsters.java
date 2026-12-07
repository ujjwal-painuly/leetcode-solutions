class Solution {
    public int minimumBuckets(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 'H') {

                if (i > 0 && arr[i - 1] == 'b') {
                    continue;
                }

                if (i + 1 < n && arr[i + 1] == '.') {
                    count++;
                    arr[i + 1] = 'b';
                }
                else if (i > 0 && arr[i - 1] == '.') {
                    count++;
                    arr[i - 1] = 'b';
                }
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}