import java.util.*;

public class FindDuplicates {

    public static void main(String[] args) {
        int[] arr = {4, 2, 7, 4, 9, 2, 1};

        List<Integer> duplicates = findDuplicates(arr);
        System.out.println("✅ Duplicates: " + duplicates);
    }

    public static List<Integer> findDuplicates(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        for (int num : arr) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }

        return new ArrayList<>(duplicates);
    }
}
