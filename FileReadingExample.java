import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class FileReadingExample {
    public static void main(String[] args) {
        // Step 1: Read the file into a 2D grid
        List<char[]> gridList = new ArrayList<>();
    //the try sequence creates the scanner and reads in the file and calls a while loop to scan each line and each direction.
        try (Scanner fileScanner = new Scanner(new File("src/input.txt"))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (!line.isEmpty()) {
                    // Split by spaces and convert to chars
                    String[] parts = line.split(" ");
                    char[] row = new char[parts.length];
                    for (int i = 0; i < parts.length; i++) {
                        row[i] = parts[i].charAt(0);
                    }
                    gridList.add(row);
                }
            }
        } catch (FileNotFoundException e) {  //this catches the file and displays the file not found phrase.
            System.out.println("File not found!");
            return;
        }

        // Convert List to 2D char array
        char[][] grid = gridList.toArray(new char[0][]);

        // This asks the user for a word
        Scanner userInput = new Scanner(System.in);
        System.out.print("Enter a word to search for: ");
        String word = userInput.next().toUpperCase();

        // This searches in all 8 directions
        if (searchWord(grid, word)) {
            System.out.println(word + " FOUND in grid!");
        } else {
            System.out.println(word + " NOT found in grid.");
        }

        userInput.close();
    }

    // Master search function
    public static boolean searchWord(char[][] grid, String word) {
        int rows = grid.length;
        int cols = grid[0].length;

        // All 8 directions (dr, dc)
        int[][] directions = {
                {0, 1},   // right →
                {0, -1},  // left ←
                {1, 0},   // down ↓
                {-1, 0},  // up ↑
                {1, 1},   // down-right ↘
                {1, -1},  // down-left ↙
                {-1, -1}, // up-left ↖
                {-1, 1}   // up-right ↗
        };

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                for (int[] d : directions) {
                    if (checkDirection(grid, word, r, c, d[0], d[1])) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // Checks one direction starting at (row, col)
    private static boolean checkDirection(char[][] grid, String word, int row, int col, int dr, int dc) {
        int rows = grid.length;
        int cols = grid[0].length;

        for (int i = 0; i < word.length(); i++) {
            int r = row + dr * i;
            int c = col + dc * i;

            // Out of bounds
            if (r < 0 || r >= rows || c < 0 || c >= cols) {
                return false;
            }

            // Character mismatch
            if (grid[r][c] != word.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}