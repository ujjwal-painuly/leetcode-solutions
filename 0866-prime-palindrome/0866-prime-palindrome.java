class Solution {

    public int primePalindrome(int n) {

        if (n >= 8 && n <= 11) {
            return 11;
        }

        for (int i = 1; i < 100000; i++) {

            String s = String.valueOf(i);

            String rev = "";

            for (int j = s.length() - 2; j >= 0; j--) {
                rev = rev + s.charAt(j);
            }

            int num = Integer.parseInt(s + rev);

            if (num >= n && isPrime(num)) {
                return num;
            }
        }

        return -1;
    }

    public boolean isPrime(int n) {

        if (n < 2) return false;

        for (int i = 2; i * i <= n; i++) {

            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}