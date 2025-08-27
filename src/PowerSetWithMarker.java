public class PowerSetWithMarker {

    static int[] input = {1, 2, 3};

    public static void main(String[] args) {
        boolean[] marker = new boolean[input.length]; // true = included
        dfs(0, marker);
    }

    /**
     * DFS to generate power set using marker array
     * @param index   current index in input array
     * @param marker  boolean array indicating which elements are selected
     */
    public static void dfs(int index, boolean[] marker) {
        // Base case not needed explicitly — print at every recursion level
        printSubset(marker);

        // Loop to make DFS calls
        for (int i = index; i < input.length; i++) {
            marker[i] = true;         // Mark current element as included
            dfs(i + 1, marker);       // Recurse for next elements
            marker[i] = false;        // Backtrack (unmark current element)
        }
    }

    /**
     * Prints current subset based on marker array
     */
    public static void printSubset(boolean[] marker) {
        System.out.print("[");
        boolean isFirst = true;
        for (int i = 0; i < marker.length; i++) {
            if (marker[i]) {
                if (!isFirst) System.out.print(", ");
                System.out.print(input[i]);
                isFirst = false;
            }
        }
        System.out.println("]");
    }
}
