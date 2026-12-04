import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static long solvePart1(List<String> grid) {
        int rows = grid.size();
        int cols = rows > 0 ? grid.get(0).length() : 0;

        //convert each row into a BitSet mask ('#' -> true, '.' -> false)
        BitSet[] masks = new BitSet[rows];
        for (int r = 0; r < rows; r++) {
            masks[r] = new BitSet(cols);
            String row = grid.get(r);
            for (int c = 0; c < cols; c++) {
                if (row.charAt(c) == '#') {
                    masks[r].set(c);
                }
            }
        }

        long totalSquares = 0;
        int maxSide = Math.min(rows, cols);

        for (int r1 = 0; r1 < rows; r1++) {
            for (int d = 1; d < Math.min(rows - r1, maxSide); d++) {
                BitSet both = (BitSet) masks[r1].clone();
                both.and(masks[r1 + d]);

                // Shift right by d positions: bits at index >= d move to index - d
                BitSet shifted = both.get(d, cols);
                both.and(shifted);

                totalSquares += both.cardinality();
            }
        }

        return totalSquares;
    }

    private static boolean isTree(List<String> grid, int rows, int cols, int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols && grid.get(r).charAt(c) == '#';
    }

    public static long solvePart2(List<String> grid) {
        int rows = grid.size();
        int cols = rows > 0 ? grid.get(0).length() : 0;

        // Collect all '#' coordinates as [row, col] pairs
        List<int[]> trees = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            String row = grid.get(r);
            for (int c = 0; c < cols; c++) {
                if (row.charAt(c) == '#') {
                    trees.add(new int[]{r, c});
                }
            }
        }

        long count = 0;
        int n = trees.size();

        for (int i = 0; i < n; i++) {
            int r1 = trees.get(i)[0];
            int c1 = trees.get(i)[1];

            for (int j = 0; j < n; j++) {
                if (i == j) {
                    continue;
                }
                int r2 = trees.get(j)[0];
                int c2 = trees.get(j)[1];

                int dr = r2 - r1;
                int dc = c2 - c1;

                //rotate (dr, dc) 90 degrees to (-dc, dr) to project P3 and P4
                int r3 = r2 - dc, c3 = c2 + dr;
                int r4 = r1 - dc, c4 = c1 + dr;

                if (isTree(grid, rows, cols, r3, c3) && isTree(grid, rows, cols, r4, c4)) {
                    count++;
                }
            }
        }

        return count / 4;
    }

    public static long solve(List<String> grid, String part) {
        if (part.equals("1")) {
            return solvePart1(grid);
        }
        return solvePart2(grid);
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner console = new Scanner(System.in);
        System.out.print("Which part do you want to solve? (1 or 2): ");
        String part = console.next().trim();
        while (!part.equals("1") && !part.equals("2")) {
            System.out.print("Please enter 1 or 2: ");
            part = console.next().trim();
        }

        List<String> grid = new ArrayList<>();
        try (Scanner fileScanner = new Scanner(new File("../input.txt"))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (!line.isEmpty()) {
                    grid.add(line);
                }
            }
        }

        System.out.println(solve(grid, part));
    }
}