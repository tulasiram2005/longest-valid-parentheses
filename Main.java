import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static int longestValidParentheses(String s) {
        int n = s.length();
        int best = 0, start = 0, balance = 0, suffix = 0;

        for (int i = 0; i < n; i++) {
            balance += s.charAt(i) == '(' ? 1 : -1;
            if (balance == 0) {
                best = Math.max(best, i + 1 - start);
                suffix = i + 1;
            } else if (balance < 0) {
                // No valid substring can cross an unmatched closing parenthesis.
                start = suffix = i + 1;
                if (n - start <= best) return best;
                balance = 0;
            }
        }

        // Only the tail after the last balanced boundary can improve the result.
        // Its unmatched opens cannot contribute to any balanced substring.
        if (n - suffix - balance <= best) return best;

        // The tail starts with an unmatched '(', so skip that character too.
        return scanBackward(s, suffix + 1, best);
    }

    private static int scanBackward(String s, int start, int best) {
        int end = s.length();
        int balance = 0;
        for (int i = end - 1; i >= start; i--) {
            balance += s.charAt(i) == ')' ? 1 : -1;
            if (balance == 0) {
                best = Math.max(best, end - i);
            } else if (balance < 0) {
                end = i;
                if (end - start <= best) break;
                balance = 0;
            }
        }
        return best;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String line = reader.readLine();
        System.out.println(longestValidParentheses(line == null ? "" : line));
    }
}
