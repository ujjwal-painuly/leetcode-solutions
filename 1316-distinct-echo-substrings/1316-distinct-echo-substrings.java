class Solution {
    public int distinctEchoSubstrings(String text) {
        int n = text.length();
        HashSet<String> set = new HashSet<>();

        for (int length = 1; length <= n / 2; length++) {

            for (int i = 0; i + 2 * length <= n; i++) {

                String first = text.substring(i, i + length);
                String second = text.substring(i + length, i + 2 * length);

                if (first.equals(second)) {
                    set.add(first + second);
                }
            }
        }

        return set.size();
    }
}
