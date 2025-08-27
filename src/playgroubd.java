import java.util.ArrayList;
import java.util.List;

public class playgroubd {

    public static void main(String args[]) {

        printCombinations("abcd" ,3) ;

    }

    public int noOfISlands(int[][] grid) {

        boolean[][] booleanMatrix = new boolean[grid.length][grid[0].length];

        for (int i = 0; i < grid.length; i++) {

            for (int j = 0; j < grid[0].length; j++) {

                if (grid[i][j] == 1) {

                  //  dfs(grid, i, j, booleanMatrix);
                }
            }

        }

        return 0;
    }

    public static void printCombinations(String input , int lenth){

        char[] charArray = input.toCharArray(); ;
        boolean[] marker = new boolean[charArray.length];
        createString(charArray , lenth , 0 , "" ,marker) ;

    }

    public static void createString(char[] input, int length, int startIndex, String currentString, boolean[] marker) {

        if (currentString.length() == length) {
            System.out.println(currentString);
            return;
        }


        for (int i = 0; i < input.length; i++) {
            if (!marker[i]) {
                marker[i] = true;
                createString(input, length, startIndex + i, currentString + input[i], marker);
                marker[i] = false; // backtrack

            }
        }
    }

  public  static ArrayList<List<Integer>> createConbinationSum(int[] input , int sum){
      ArrayList<List<Integer>> output = new ArrayList<List<Integer>>();
      List<Integer> current = null ;
      backtrackSum( input , sum  ,  current , output);
      return output;
  }

    static void backtrackSum(int[] input, int sum, List<Integer> current, ArrayList<List<Integer>> output) {

        if(sum==0)
        {
            return;

        }



        for(int i = 0; i < input.length; i++) {
            sum -= input[i];
            current.add(input[i]);
            backtrackSum(input, sum, current, output);
            current.remove(current.size() - 1);
        }

        }

    }




