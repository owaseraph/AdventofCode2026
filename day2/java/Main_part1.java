import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main_part1 {
    public static void main(String[] args) throws FileNotFoundException {
        List<Character> letters = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File("../input.txt"))) {
            while (scanner.hasNext()) {
                for (char c : scanner.next().toCharArray()) {
                    letters.add(c);
                }
            }
        }
        String map_list = "roygbv";
        int curr_idx = 0;
        long result = 0;
        for (char c : letters) {
            int next_idx = map_list.indexOf(c);
            int dist = (next_idx - curr_idx + 6) % 6;
            if(dist == 0) {
                dist = 6;
            }
            result += dist;
            curr_idx = next_idx;
        }
        System.out.println(result);
    }
}