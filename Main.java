import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static int longestValidParentheses(String s) {
        int best = 0;
        int open = 0, close = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') open++;
            else close++;

            if (close > open) {
                // No valid substring can cross this unmatched closing parenthesis.
                open = close = 0;
            } else if (open == close) {
                best = Math.max(best, open + close);
            }
        }

        // The forward scan can miss a valid suffix after extra opens, as in "(()".
        open = close = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') open++;
            else close++;

            if (open > close) {
                open = close = 0;
            } else if (open == close) {
                best = Math.max(best, open + close);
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
