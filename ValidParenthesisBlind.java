
import java.util.ArrayDeque;

public class ValidParenthesisBlind {

    static boolean isValid(String s) {
        if (s == null) {
            throw new IllegalArgumentException("NO BRACKETS TO CHECK");
        } else if (s.length() == 0) {
            return true;
        }

        ArrayDeque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '[')) {
                    return false;
                }
            }

        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println("empty -> " + isValid(""));
        System.out.println("valid -> " + isValid("{()}"));
        System.out.println("mismatch1 -> " + isValid("{[([)}"));
        System.out.println("mismatch2 -> " + isValid("{})[(])"));
        System.out.println("unclosed -> " + isValid("(("));
        try {
            System.out.println("null -> " + isValid(null));
        } catch (IllegalArgumentException e) {
            System.out.println("null -> caught: " + e.getMessage());
        }
    }
}
