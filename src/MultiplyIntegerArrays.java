import java.util.*;

public class MultiplyIntegerArrays {

    public static int[] multiply(int[] num1, int[] num2) {
        int m = num1.length;
        int n = num2.length;
        int[] result = new int[m + n];

        // Multiply from end (least significant digit)
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int product = num1[i] * num2[j];
                int p1 = i + j ;
                int p2 = i + j + 1;

                int sum = product + result[p2];

                result[p2] = sum % 10;
                result[p1] += sum / 10;
            }
        }

        // Remove leading zeros
        int start = 0;
        while (start < result.length - 1 && result[start] == 0) {
            start++;
        }

        return Arrays.copyOfRange(result, start, result.length);
    }

    // Helper to print array
    public static void printArray(int[] arr) {
        for (int num : arr) System.out.print(num);
        System.out.println();
    }

    public static void main(String[] args) {
        int[] A = {1, 2, 3};
        int[] B = {4, 5};

        int[] result = multiply(A, B);
        System.out.print("Product: ");
        printArray(result);  // Output: 5535
    }
}
