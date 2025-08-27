public class SwapOddEven {

    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 5, 6, 7};

        swapOddEven(arr);

        // Print the modified array
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    /**
     * Swaps every pair of adjacent odd and even numbers in the array.
     */
    public static void swapOddEven(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            // If one is even and the next is odd, swap them
            if ((arr[i] % 2 == 0 && arr[i + 1] % 2 != 0) ||
                    (arr[i] % 2 != 0 && arr[i + 1] % 2 == 0)) {

                // Swap arr[i] and arr[i + 1]
                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;

                i++; // Skip the next one to avoid re-swapping
            }
        }
    }
}
