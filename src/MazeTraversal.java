import java.util.*;

public class MazeTraversal {

    public static void main(String[] args) {
        int[][] maze = {
                { 0, 1, 0, 0 },
                { 0, 1, 0, 1 },
                { 0, 0, 0, 1 },
                { 1, 1, 0, 0 }
        };

        int rows = maze.length;
        int cols = maze[0].length;
        boolean[][] visited = new boolean[rows][cols];

        boolean hasPath = dfs(maze, 0, 0, visited);

        if (hasPath) {
            System.out.println("Path found from Start to End.");
        } else {
            System.out.println("No path exists.");
        }
    }

    // Recursive DFS
    public static boolean dfs(int[][] maze, int x, int y, boolean[][] visited) {
        // Base cases: out of bounds, wall, or already visited
        if (x < 0 || y < 0 || x >= maze.length || y >= maze[0].length ||
                maze[x][y] == 1 || visited[x][y]) {
            return false;
        }

        // Reached destination
        if (x == maze.length - 1 && y == maze[0].length - 1) {
            return true;
        }

        visited[x][y] = true; // mark as visited

        // Try all 4 directions
        boolean foundPath =
                        dfs(maze, x + 1, y, visited) || // down
                        dfs(maze, x - 1, y, visited) || // up
                        dfs(maze, x, y + 1, visited) || // right
                        dfs(maze, x, y - 1, visited);   // left

        return foundPath;
    }
}
