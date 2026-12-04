import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main_part2 {

    public static Map<Character, Integer> countFreq(List<Character> letters){
        Map<Character, Integer> freq = new HashMap<>();
        for(char l:letters){
            freq.put(l, freq.getOrDefault(l, 0)+1);
        }
        return freq;
    }

    public static void main(String[] args) throws FileNotFoundException {
        List<Character> letters = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File("../input.txt"))) {
            while (scanner.hasNext()) {
                for (char c : scanner.next().toCharArray()) {
                    letters.add(c);
                }
            }
        }
        Map<Character, Integer> freq = countFreq(letters);
        String map_list = "rvbgyo";
        int curr_idx = 0;
        long result = 0;

        for(char c : map_list.toCharArray()) {
            if(freq.getOrDefault(c,0) > 0) {
                int next_idx = map_list.indexOf(c);
                if(curr_idx == next_idx) {
                    result+=6;
                }
                else{
                    int dist = (curr_idx - next_idx + 6) % 6;
                    if(dist == 0) {
                        dist = 6;
                    }
                    result+=dist;
                }
                result += (freq.get(c)-1)*6;
                curr_idx = next_idx;
            }
        }
        System.out.print(result);
    }
}