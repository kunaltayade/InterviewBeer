import java.util.*;

public class CombinationSum {

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    // Helper function to perform backtracking
    private static void backtrack(int[] candidates, int target, int startIndex,
                                  List<Integer> currentCombo, List<List<Integer>> result) {
        if (target == 0) {
            // Found a valid combination
            result.add(new ArrayList<>(currentCombo));
            return;
        }

        for (int i = startIndex; i < candidates.length; i++) {
            int num = candidates[i];
            if (num <= target) {
                currentCombo.add(num); // choose
                backtrack(candidates, target - num, i, currentCombo, result); // not i+1 because same number can be reused
                currentCombo.remove(currentCombo.size() - 1); // un-choose
            }
        }
    }

    // Test the code
    public static void main(String[] args) {
        int[] candidates = {2, 3, 6, 7};
        int target = 7;
        List<List<Integer>> output = combinationSum(candidates, target);

        System.out.println("Combinations summing to " + target + ":");
        for (List<Integer> combo : output) {
            System.out.println(combo);
        }
    }
}
