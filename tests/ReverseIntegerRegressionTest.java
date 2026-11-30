public class ReverseIntegerRegressionTest {
    private static void check(int input, int expected) {
        int actual = new Solution().reverse(input);
        if (actual != expected) {
            throw new AssertionError("reverse(" + input + "): expected " + expected + ", got " + actual);
        }
    }

    public static void main(String[] args) {
        check(123, 321);
        check(-123, -321);
        check(120, 21);
        check(-120, -21);
        check(0, 0);
        check(1534236469, 0);
        check(1463847412, 2147483641);
        check(1563847412, 0);
        check(Integer.MIN_VALUE, 0);
        check(Integer.MAX_VALUE, 0);
        System.out.println("PASS: reverse integer boundary tests");
    }
}
