import java.util.*;

class CountParenthese {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int length = validParanthese("(()))");
        System.out.println(length); // expected: 2
    }

    // Counts total matched parentheses length (each pair adds 2)
    public static int validParanthese(String input) {

        // Map of opening -> closing
        Map<Character, Character> refMap = new HashMap<>();
        refMap.put('(', ')');

        int count = 0;

        Stack<Character> stack = new Stack<>();

        char[] chars = input.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            char ch = chars[i];

            // If it's an opening bracket, push to stack
            if (refMap.containsKey(ch)) {
                stack.push(ch);
            } else {
                // If it's a closing bracket, check for a matching opener on stack
                if (!stack.isEmpty()) {
                    char top = stack.peek();
                    Character close = refMap.get(top);
                    if (close != null && close == ch) {
                        stack.pop();
                        count += 2; // one valid pair found
                    }
                }
            }
        }

        return count;
    }
}
