
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public final class BalancedParenthesis {

    // Mapping of opening to closing brackets
    private static final Map<Character, Character> brackets = new HashMap<>();
    static {
        brackets.put('(', ')');
        brackets.put('[', ']');
        brackets.put('{', '}');
    }

    // Private constructor to prevent instantiation
    private BalancedParenthesis() {}

    /**
     * Checks if the given string has balanced parentheses.
     * Supports: (), [], {}
     *
     * @param str the input string containing only brackets
     * @return true if all brackets are balanced and properly nested
     */
    public static boolean isBalanced(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Input string must not be null or empty");
        }

        Stack<Character> stack = new Stack<>();

        // Traditional for loop to iterate through characters
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (brackets.containsKey(ch)) {
                // Opening bracket → push to stack
                stack.push(ch);
            } else if (brackets.containsValue(ch)) {
                // Closing bracket → check for match
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (brackets.get(top) != ch) {
                    return false;
                }
            } else {
                // Invalid character
                return false;
            }
        }

        // Final check: stack must be empty if balanced
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isBalanced("()"));         // true
        System.out.println(isBalanced("({[]})"));     // true
        System.out.println(isBalanced("({[})"));      // false
        System.out.println(isBalanced("{[()]}"));     // true
        System.out.println(isBalanced("{[(])}"));     // false
    }
}
