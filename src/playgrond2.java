import java.util.ArrayList;
import java.util.List;

public class playgrond2 {

    public static void main(String[] args) {
        // coin change problem
       // int[] input = {1, 2, 5, 6, 8};
        int sum = 11;
        int[] input = {2, 3, 6, 7};
        int target = 7;
 /*       List<List<Integer>> output = combinationSum(input, target);


        System.out.println("Combinations summing to " + target + ":");
        for (List<Integer> combo : output) {
            System.out.println(combo);
        }
*/
        permutate( input);

    }

    public static void permutate(int[] input) {

        boolean[] marker = new boolean[input.length];

        printCombinations(input, 0, marker);

        // This method is not used in the current context, but can be implemented if needed.
    }


    static void printCombinations(int[] input, int start,boolean[] marker) {

        if (input.length == 0) {
            return; // No input to process
        }

        for (int i = start; i < input.length; i++) {
            if (!marker[i]) { // If this number is not used yet
                marker[i] = true; // Mark it as used
                //System.out.println("["+input[i] + "] "); // Print the number
                printCombinations(input, start + 1, marker); // Recur with the next index
                marker[i] = false; // Backtrack and unmark the number
            }
        }
    }

    public static List<List<Integer>> combinationSum(int[] input, int target) {
        ArrayList<Integer> currentList = new ArrayList<>();
        ArrayList<List<Integer>> result = new ArrayList<List<Integer>>();
        combinationSum(input, target,0, currentList, result); // kee
        return result;
    }

    public static void combinationSum(int[] input, int currentSum, int startindex, ArrayList<Integer> cuurentList, ArrayList<List<Integer>> result) {


        if (currentSum == 0) {
            result.add(new ArrayList<>(cuurentList));
            return;
        }

        for (int i = 0; i < input.length; i++) {

            if (input[i] <= currentSum) { // check if the current number can be used
                {
                    cuurentList.add(input[i]); // choose the number
                    combinationSum(input, currentSum - input[i],  i,  cuurentList, result); // keep the same signature/seed
                    cuurentList.remove(cuurentList.size() - 1);

                }


            }


        }

    }
}
