public class prefix {
    
    public static void main(String[] args) {
        String[] strs = {"flower", "flow", "flight"};
        System.out.println(longestCommonPrefix(strs)); // Output: "fl"
        
        String[] strs2 = {"dog", "racecar", "car"};
        System.out.println(longestCommonPrefix(strs2)); // Output: ""
    }


    static String longestCommonPrefix(String[] input) {
        if (input == null || input.length == 0) {
            return "";
        }

        String first = input[0];
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < first.length(); i++) {
            char c = first.charAt(i);

            for (int j = 1; j < input.length; j++) {
                if (c == input[j].charAt(i)) {
                    // If the character matches, continue checking
                    continue;
                } else if (i >= input[j].length() || input[j].charAt(i) != c) {
                    // If we reach the end of any string or a mismatch occurs, return the result
                    return result.toString();
                }
            }

            result.append(c);
        }

        return result.toString();
    }
    
    
    
    
}