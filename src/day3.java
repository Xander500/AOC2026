import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class day3 {
    public static void main(String[] args) throws FileNotFoundException {

        //make grid
        Scanner s = new Scanner(new File("src/input3.txt"));
        String[][] grid = new String[141][141];
        for (int i = 0; i < grid.length; i++) {
            String current = s.nextLine();
           for (int k = 0; k < grid[0].length; k++) {
               grid[i][k] = String.valueOf(current.charAt(k));
           }
        }

        // iteration for each coordinate as the top left of our grid, then shift each point by 1 for each length available for the given size of the box, minus
        // one, so we don't recount a perfect rotation 90 degree of the box
        int count = 0;
        for (int y = 0; y < grid.length; y++) {
            for (int x = 0; x < grid.length; x++) {
                for (int box = 1; x + box < grid.length; box++) {
                    for (int r = 0; r < box; r++) {
                        if (check(grid, x + r, y) && check(grid, x + box, y + r) && check(grid, x + box - r, y + box) && check(grid, x, y + box - r)) {
                            count++;
                        }
                    }
                }
            }
        }

        System.out.println(count);

    }

    public static boolean validate(String[][] grid, int y, int x) {
        if (y < 0 || x < 0) {
           return false;
        }
        if (y >= grid.length || x >= grid.length) {
            return false;
        }
        return true;
    }

    public static boolean check(String[][] grid, int col, int row) {
        return validate(grid, row, col) && grid[row][col].equals("#");

    }

}
