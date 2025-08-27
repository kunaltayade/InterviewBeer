import java.util.Arrays;

public class TopKEments {


    public static void main(String args[]) {
        int[] ingg = {6,7,9,4} ;
        int[] out = topKememnts(ingg,2);
        System.out.println(Arrays.toString(out));
    }

    public static int[] topKememnts(int[] input, int k) {
        int[] result = new int[k];
        int max = 0;
        int maxindex = 0;
        int currindex = 0;

        for (int i = 0; i < k; i++) {

            for (int j = 0; j < input.length; j++) {

                if (input[j] > max) {
                    max = input[j];
                    maxindex = j;
                }


            }
            input[maxindex] = 0;
            result[currindex] = max;
            currindex++;
            max=0;
        }

        return result;

    }
}

