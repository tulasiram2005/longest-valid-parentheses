public class MainTest {
    private static void check(String s, int expected) {
        int actual = Main.longestValidParentheses(s);
        if (actual != expected) {
            throw new AssertionError(s + " expected " + expected + ", got " + actual);
        }
    }

    // Independent reference for short strings. Try every possible starting index.
    private static int bruteForce(String s) {
        int best = 0;
        for (int start = 0; start < s.length(); start++) {
            int balance = 0;
            for (int end = start; end < s.length(); end++) {
                balance += s.charAt(end) == '(' ? 1 : -1;
                if (balance < 0) break;
                if (balance == 0) best = Math.max(best, end - start + 1);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        check("(()", 2);
        check(")()())", 4);
        check("", 0);
        check("()(())", 6);
        check("()())((", 4);       // Too little input remains after a reset.
        check("()()((()", 4);      // The tail has too few closing parentheses.
        check("()(()())", 8);      // Adjacent balanced groups belong together.
        check("()((())()", 6);     // A longer answer is hidden in the tail.
        check("((" + "()".repeat(14999), 29998);
        check("()".repeat(15000), 30000);
        check("(".repeat(15000) + ")".repeat(15000), 30000);
        check("(".repeat(30000), 0);
        check(")".repeat(30000), 0);

        for (int n = 0; n <= 16; n++) {
            for (int mask = 0; mask < (1 << n); mask++) {
                StringBuilder input = new StringBuilder();
                for (int i = 0; i < n; i++) {
                    input.append((mask & (1 << i)) == 0 ? '(' : ')');
                }
                String s = input.toString();
                check(s, bruteForce(s));
            }
        }
        System.out.println("All tests passed.");
    }
}
