import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static int minInstructions(String barcode) {
        int n = barcode.length();
        for (int p = 1; p <= n; p++) {
            boolean valid = true;
            for (int offset = 0; offset < p; offset++) {
                char expected = '\0';
                for (int i = offset; i < n; i += p) {
                    char ch = barcode.charAt(i);
                    if (ch != '?') {
                        if (expected == '\0') {
                            expected = ch;
                        } else if (ch != expected) {
                            valid = false;
                            break;
                        }
                    }
                }
                if (!valid) {
                    break;
                }
            }
            if (valid) {
                return p;
            }
        }
        return n;
    }

    public static long solvePart1(List<String> barcodes) {
        long total = 0;
        for (String barcode : barcodes) {
            total += minInstructions(barcode);
        }
        return total;
    }

    public static long solvePart2(List<String> barcodes) {
        String combined = String.join("", barcodes);
        return minInstructions(combined);
    }

    public static long solve(List<String> barcodes, int part) {
        if (part == 1) {
            return solvePart1(barcodes);
        }
        return solvePart2(barcodes);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Which part do you want to solve? (1 or 2): ");
            String partInput = scanner.nextLine().trim();
            while (!partInput.equals("1") && !partInput.equals("2")) {
                System.out.print("Please enter 1 or 2: ");
                partInput = scanner.nextLine().trim();
            }
            int part = Integer.parseInt(partInput);

            Path inputPath = Paths.get("../input.txt");
            if (!Files.exists(inputPath)) {
                System.err.println("Error: Could not open ../input.txt");
                System.exit(1);
            }

            List<String> barcodes = new ArrayList<>();
            for (String rawLine : Files.readAllLines(inputPath)) {
                String line = rawLine.trim();
                if (!line.isEmpty()) {
                    barcodes.add(line);
                }
            }

            System.out.println(solve(barcodes, part));
        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());
            System.exit(1);
        }
    }
}