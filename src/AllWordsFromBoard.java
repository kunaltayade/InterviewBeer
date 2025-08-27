import java.util.*;

public class AllWordsFromBoard {

    public static void main(String[] args) {
        char[][] board = {
                {'t', 'a', 'y', 'o'},
                {'a', 'd', 'c', 'e'},
                {'o', 'd', 'f', 'm'},
                {'g', 'h', 'i', 'j'}
        };

        // Dictionary of valid words
        Set<String> dictionary = new HashSet<>(Arrays.asList(
                "tayo", "adce", "odfm", "ghij", "cat", "code", "ace", "dad", "toad", "aid", "jam"
        ));

        System.out.println("📌 Words found in board:");
        printAllWords(board, dictionary);
    }

    public static void printAllWords(char[][] board, Set<String> dictionary) {
        int rows = board.length;
        int cols = board[0].length;
        boolean[][] visited = new boolean[rows][cols];

        Set<String> foundWords = new HashSet<>();

        // Start DFS from every cell
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                dfs(board, visited, i, j, "", dictionary, foundWords);
            }
        }

        for (String word : foundWords) {
            System.out.println("✅ " + word);
        }
    }

    private static void dfs(char[][] board, boolean[][] visited, int i, int j,
                            String currentWord, Set<String> dictionary, Set<String> foundWords) {
        int rows = board.length;
        int cols = board[0].length;

        if (i < 0 || j < 0 || i >= rows || j >= cols || visited[i][j]) return;

        currentWord += board[i][j];

        // If word found in dictionary
        if (dictionary.contains(currentWord)) {
            foundWords.add(currentWord);
        }

        visited[i][j] = true;

        // Explore neighbors in 4 directions
            dfs(board, visited, i + 1, j, currentWord, dictionary, foundWords); // down
            dfs(board, visited, i - 1, j, currentWord, dictionary, foundWords); // up
            dfs(board, visited, i, j + 1, currentWord, dictionary, foundWords); // right
            dfs(board, visited, i, j - 1, currentWord, dictionary, foundWords); // left

            visited[i][j] = false; // backtrack
        }
    }
