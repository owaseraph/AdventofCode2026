import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static Map<Integer, Set<Integer>> parseGraph(List<String> lines) {
        Map<Integer, Set<Integer>> adj = new HashMap<>();
        for (String line : lines) {
            String[] parts = line.split("-");
            int u = Integer.parseInt(parts[0]);
            adj.putIfAbsent(u, new HashSet<>());
            for (String token : parts[1].split(",")) {
                int v = Integer.parseInt(token);
                adj.putIfAbsent(v, new HashSet<>());
                adj.get(u).add(v);
                adj.get(v).add(u);
            }
        }
        return adj;
    }

    public static Map<Integer, Integer> bfsDistances(Map<Integer, Set<Integer>> adj, int start) {
        Map<Integer, Integer> dist = new HashMap<>();
        Queue<Integer> queue = new ArrayDeque<>();
        dist.put(start, 0);
        queue.add(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            int du = dist.get(u);
            for (int v : adj.get(u)) {
                if (!dist.containsKey(v)) {
                    dist.put(v, du + 1);
                    queue.add(v);
                }
            }
        }
        return dist;
    }

    public static int[][] untangleGrid(Map<Integer, Set<Integer>> adj) {
        int n = (int) Math.round(Math.sqrt(adj.size()));
        if (n == 1) {
            int only = adj.keySet().iterator().next();
            return new int[][]{{only}};
        }

        int c1 = -1;
        for (Map.Entry<Integer, Set<Integer>> entry : adj.entrySet()) {
            if (entry.getValue().size() == 2) {
                c1 = entry.getKey();
                break;
            }
        }

        int prev = c1;
        int curr = adj.get(c1).iterator().next();
        while (adj.get(curr).size() != 2) {
            for (int v : adj.get(curr)) {
                if (v != prev && adj.get(v).size() <= 3) {
                    prev = curr;
                    curr = v;
                    break;
                }
            }
        }
        int c2 = curr;

        Map<Integer, Integer> d1 = bfsDistances(adj, c1);
        Map<Integer, Integer> d2 = bfsDistances(adj, c2);

        int[][] grid = new int[n][n];
        for (int u : adj.keySet()) {
            int r = (d1.get(u) + d2.get(u) - (n - 1)) / 2;
            int c = (d1.get(u) - d2.get(u) + (n - 1)) / 2;
            grid[r][c] = u;
        }
        return grid;
    }

    private static long mapAxis(
            long v1, long v2, long v3,
            long dr2, long dc2, long dr3, long dc3,
            long dr, long dc, long det) {
        long dv2 = v2 - v1;
        long dv3 = v3 - v1;
        long stepR = dv2 * dc3 - dv3 * dc2;
        long stepC = dr2 * dv3 - dr3 * dv2;
        return v1 + (stepR * dr + stepC * dc) / det;
    }

    public static long[] transformCoords(
            long[] p1Rc, long[] p1Xy,
            long[] p2Rc, long[] p2Xy,
            long[] p3Rc, long[] p3Xy,
            long[] targetRc) {
        long r1 = p1Rc[0], c1 = p1Rc[1];
        long dr2 = p2Rc[0] - r1, dc2 = p2Rc[1] - c1;
        long dr3 = p3Rc[0] - r1, dc3 = p3Rc[1] - c1;

        long det = dr2 * dc3 - dr3 * dc2;
        long dr = targetRc[0] - r1, dc = targetRc[1] - c1;

        long x = mapAxis(p1Xy[0], p2Xy[0], p3Xy[0], dr2, dc2, dr3, dc3, dr, dc, det);
        long y = mapAxis(p1Xy[1], p2Xy[1], p3Xy[1], dr2, dc2, dr3, dc3, dr, dc, det);
        return new long[]{x, y};
    }

    public static String solvePart1(List<String> lines) {
        Map<Integer, Set<Integer>> adj = parseGraph(lines);
        int[][] grid = untangleGrid(adj);
        int mid = grid.length / 2;
        return Integer.toString(grid[mid][mid]);
    }

    public static String solvePart2(List<String> lines) {
        Map<Integer, Set<Integer>> adj = parseGraph(lines);
        int[][] grid = untangleGrid(adj);
        int n = grid.length;

        Map<Integer, long[]> pos = new HashMap<>();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                pos.put(grid[r][c], new long[]{r, c});
            }
        }

        long[] mapped = transformCoords(
                pos.get(1), new long[]{47, 30},
                pos.get(2), new long[]{29, 59},
                pos.get(3), new long[]{56, 35},
                pos.get(2026)
        );
        return mapped[0] + "," + mapped[1];
    }

    public static String solve(List<String> lines, int part) {
        if (part == 1) {
            return solvePart1(lines);
        }
        return solvePart2(lines);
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

            List<String> lines = new ArrayList<>();
            for (String rawLine : Files.readAllLines(inputPath)) {
                String line = rawLine.trim();
                if (!line.isEmpty()) {
                    lines.add(line);
                }
            }

            System.out.println(solve(lines, part));
        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());
            System.exit(1);
        }
    }
}