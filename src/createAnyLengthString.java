

import java.util.ArrayList;
import java.util.List;

public class createAnyLengthString {
    public static List<String> generateCombinations(String input, int k) {
        List<String> result = new ArrayList<>();
        anyLengthString(input, 0, new StringBuilder(), k, result);
        return result;
    }

    private static void anyLengthString(String input, int start, StringBuilder current, int k, List<String> result) {
        if (current.length() == k) {
            result.add(current.toString());
            return;
        }

        for (int i = start; i < input.length(); i++) {
            current.append(input.charAt(i)); /// add to current string
            anyLengthString(input, i + 1, current, k, result);
            current.deleteCharAt(current.length() - 1); // backtrack delete from end
        }
    }

    public static void main(String[] args) {
        List<String> combos = generateCombinations("abcdef", 3);
        System.out.println("Total: " + combos.size());
        for (String s : combos) {
            System.out.println(s);
        }
    }
}

