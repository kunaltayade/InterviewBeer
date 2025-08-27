// Renamed from 'soltution' to 'Solution' - class names should start with uppercase and be spelled correctly
public class SolutionIncreamentBy1 {

    public static void main(String[] args) {
        int[] myInput = {9,8, 9};

        // CHANGED: Fixed method call and printing
        int[] out = incrementNumber(myInput);

        // CHANGED: Properly printing the array using loop instead of printing object reference
        for (int digit : out) {
            System.out.print(digit + " ");
        }
    }

    public static int[] incrementNumber(int[] input) {
        int n = input.length;

        // CHANGED: Simplified logic to handle carry more cleanly
        for (int i = n - 1; i >= 0; i--) {
            if (input[i] < 9) {
                input[i]++; // No carry required
                return input; // CHANGED: Return immediately once incremented
            }

            // CHANGED: Set to 0 and continue carry
            input[i] = 0;
        }

        // CHANGED: If loop completes, all were 9 — need new array with extra digit
        int[] result = new int[n + 1];
        result[0] = 1; // 999 -> 1000
        return result;
    }
}
