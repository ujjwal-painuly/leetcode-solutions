
import java.util.*;

class Solution {
    public int distinctEchoSubstrings(String text) {

        int n = text.length();
        HashSet<String> set = new HashSet<>();

        for (int length = 1; length <= n / 2; length++) {

            for (int i = 0; i  <= n- 2 * length; i++) {

                boolean flag = true;

                for (int k = 0; k < length; k++) {

                    if (text.charAt(i + k) != text.charAt(i + length + k)) {
                        flag = false;
                        break;
                    }
                }

                if (flag) {
                    set.add(text.substring(i, i + 2 * length));
                }
            }
        }

        return set.size();
    }
}
