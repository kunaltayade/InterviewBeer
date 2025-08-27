public class rotatedMatrox {

    private static int[][] RotateMatrix(int[][] matrix, int R) {
        int[][] rotated = new int[R][R];

        // Rotate 90 degrees clockwise
        for (int i = 0; i < R; ++i) {
            for (int j = 0; j < R; ++j) {
                rotated[j][R - 1 - i] = matrix[i][j];
            }
        }

        return rotated;
    }

    // Helper to print the matrix
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }
    }

    // Test the function
    public static void main(String[] args) {
        int[][] image = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[][] out =    RotateMatrix(image , 3);
        System.out.println("Rotated Matrix:");
        printMatrix(out);
    }

}
