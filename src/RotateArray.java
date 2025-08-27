public class RotateArray {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;

        rotateArray(arr, k);

        // Print the rotated array
        for (int num : arr) {
            System.out.println(num + " ");
        }

    }

    public static void rotateArray(int[] arr, int k) {


        for (int i = 0; i < k; i++) {

            for (int j = arr.length - 1; j > i; j--) {

                int temp = arr[j];
                arr[j] = arr[j - 1];
                ;
                arr[j - 1] = temp;

            }
        }
    }
}
