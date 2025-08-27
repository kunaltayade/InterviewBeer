import java.util.HashSet;
public class LongestSubstringWithoutRepeat {
    public static int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        int n = s.length();
        HashSet<Character> set = new HashSet<>();

        int i = 0, j = 0;

        while (j < n) {
            char ch = s.charAt(j);
            if (!set.contains(ch)) {
                set.add(ch);
                maxLength = Math.max(maxLength, j - i + 1);
                j++;
            } else {
                set.remove(s.charAt(i));
                i++;
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String input = "bcabcebc";
        int result = lengthOfLongestSubstring(input);
        System.out.println("Length of longest substring without repeating characters: " + result);
    }
}
