
    import java.util.*;

    public class GroupAnagrams {

        public static List<List<String>> groupAnagrams(String[] strs) {
            Map<String, List<String>> map = new HashMap<>();

            for (String word : strs) {
                // Convert word to character array, sort it, then back to string
                char[] chars = word.toCharArray();
                Arrays.sort(chars);
                String sorted = new String(chars);

                // Group anagrams using the sorted string as the key
                map.computeIfAbsent(sorted, k->new ArrayList<>()).add(word);
            }

            // Return all grouped lists
            return new ArrayList<>(map.values());
        }

        public static void main(String[] args) {
            String[] input = {"eat", "tea", "tan", "ate", "nat", "bat"};
            List<List<String>> result = groupAnagrams(input);

            for (List<String> group : result) {
                System.out.println(group);
            }
        }
    }


