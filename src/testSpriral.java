import java.util.ArrayList;

public class testSpriral {

    public static void main(String[] args) {
        int[][] input = new int[][]{{1, 2, 3},
                                     {4, 5, 6},
                                      {7, 8, 9}};


        ArrayList<Integer> output = spiralOrder(input) ;
        System.out.println(output);

    }
    public static ArrayList<Integer> spiralOrder(int[][] matrix) {
        ArrayList<Integer> result = new ArrayList<Integer>();

        if(matrix == null || matrix.length == 0) return result;

        int widthmy = matrix.length;
        int height = matrix[0].length;

        int x=0;
        int y=0;

        while(widthmy>0 && height>0){

            //if one row/column left, no circle can be formed
            if(widthmy==1){
                for(int i=0; i<height; i++){
                    result.add(matrix[x][y++]);
                }
                break;
            }else if(height==1){
                for(int i=0; i<widthmy; i++){
                    result.add(matrix[x++][y]);
                }
                break;
            }

            //below, process a circle

            //top - move right
            for(int i=0;i<height-1;i++){
                result.add(matrix[x][y++]);
            }

            //right - move down
            for(int i=0;i<widthmy-1;i++){
                result.add(matrix[x++][y]);
            }

            //bottom - move left
            for(int i=0;i<height-1;i++){
                result.add(matrix[x][y--]);
            }

            //left - move up
            for(int i=0;i<widthmy-1;i++){
                result.add(matrix[x--][y]);
            }

            x++;
            y++;
            widthmy=widthmy-2;
            height=height-2;
        }

        return result;
    }
}