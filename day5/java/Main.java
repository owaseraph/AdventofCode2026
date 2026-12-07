import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Main {
    enum OpType {
        OCT, BKSP, MUL, DIV, REPLACE, APPEND
    }

    static class Button {
        final OpType op;
        final long arg;
        final String oldStr;
        final String newStr;

        Button(OpType op, long arg, String oldStr, String newStr) {
            this.op = op;
            this.arg = arg;
            this.oldStr = oldStr;
            this.newStr = newStr;
        }
    }

    public static Button parseButton(String raw) {
        String cmd = raw.substring(1, raw.length() - 1);
        if (cmd.equals("oct")) {
            return new Button(OpType.OCT, 0, "", "");
        }
        if (cmd.equals("bksp")) {
            return new Button(OpType.BKSP, 0, "", "");
        }
        if (cmd.startsWith("*")) {
            return new Button(OpType.MUL, Long.parseLong(cmd.substring(1)), "", "");
        }
        if (cmd.startsWith("/")) {
            return new Button(OpType.DIV, Long.parseLong(cmd.substring(1)), "", "");
        }
        int arrow = cmd.indexOf("->");
        if (arrow != -1) {
            return new Button(OpType.REPLACE, 0, cmd.substring(0, arrow), cmd.substring(arrow + 2));
        }
        return new Button(OpType.APPEND, Long.parseLong(cmd), "", cmd);
    }

    public static long toOctalAsDecimal(long val) {
        if (val == 0) {
            return 0;
        }
        long res = 0;
        long place = 1;
        while (val > 0) {
            res += (val % 8) * place;
            val /= 8;
            place *= 10;
        }
        return res;
    }

    public static long pressButton(long val, Button btn) {
        switch (btn.op) {
            case OCT:
                return toOctalAsDecimal(val);
            case BKSP:
                return val / 10;
            case MUL:
                return val * btn.arg;
            case DIV:
                return val / btn.arg;
            case REPLACE:
                return Long.parseLong(Long.toString(val).replace(btn.oldStr, btn.newStr));
            case APPEND:
                if (val == 0) {
                    return btn.arg;
                }
                return Long.parseLong(Long.toString(val) + btn.newStr);
            default:
                return val;
        }
    }

    public static long solvePart1(List<Button> buttons) {
        Set<Long> visited = new HashSet<>();
        List<Long> frontier = new ArrayList<>();
        visited.add(0L);
        frontier.add(0L);

        for (int step = 0; step < 3; step++) {
            List<Long> nextFrontier = new ArrayList<>();
            for (long pos : frontier) {
                for (Button btn : buttons) {
                    long nxt = pressButton(pos, btn);
                    if (visited.add(nxt)) {
                        nextFrontier.add(nxt);
                    }
                }
            }
            frontier = nextFrontier;
        }

        long total = 0;
        for (long v : visited) {
            total += v;
        }
        return total;
    }

    public static long solvePart2(List<Button> buttons) {
        boolean[] visited = new boolean[10000];
        List<Integer> frontier = new ArrayList<>();
        visited[0] = true;
        frontier.add(0);

        while (!frontier.isEmpty()) {
            List<Integer> nextFrontier = new ArrayList<>();
            for (int pos : frontier) {
                for (Button btn : buttons) {
                    long nxt = pressButton(pos, btn);
                    if (nxt >= 0 && nxt <= 9999 && !visited[(int) nxt]) {
                        visited[(int) nxt] = true;
                        nextFrontier.add((int) nxt);
                    }
                }
            }
            frontier = nextFrontier;
        }

        long total = 0;
        for (int v = 0; v < 10000; v++) {
            if (visited[v]) {
                total += v;
            }
        }
        return total;
    }

    public static long solve(List<Button> buttons, int part) {
        if (part == 1) {
            return solvePart1(buttons);
        }
        return solvePart2(buttons);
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

            List<Button> buttons = new ArrayList<>();
            String content = Files.readString(inputPath).trim();
            if (!content.isEmpty()) {
                for (String token : content.split("\\s+")) {
                    buttons.add(parseButton(token));
                }
            }

            System.out.println(solve(buttons, part));
        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());
            System.exit(1);
        }
    }
}