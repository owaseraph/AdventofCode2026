import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main{
    public static Map<Integer, Integer> countFreq(List<Integer> numbers){
        Map<Integer, Integer> freq = new HashMap<>();
        for(int num:numbers){
            freq.put(num, freq.getOrDefault(num, 0)+1);
        }
        return freq;
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        System.out.print("Which part do you want to solve? (1 or 2): ");
        int part = input.nextInt();
        while (part != 1 && part != 2) {
            System.out.print("Please enter 1 or 2: ");
            part = input.nextInt();
        }

        List<Integer> numbers = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File("../input.txt"))) {
            while (scanner.hasNextInt()) {
                numbers.add(scanner.nextInt());
            }
        }

        Map<Integer, Integer> freq = countFreq(numbers);

        //copy entries into a list
        List<Map.Entry<Integer, Integer>> sortedFreq = new ArrayList<>(freq.entrySet());
        if (part == 1) {
            sortedFreq.sort(Map.Entry.<Integer, Integer>comparingByValue().reversed());
        } else {
            sortedFreq.sort(Map.Entry.<Integer, Integer>comparingByValue());
        }
        long result = 1;
        int limit = Math.min(3, sortedFreq.size());
        for (int i = 0; i < limit; i++) {
            result *= sortedFreq.get(i).getKey();
        }

        System.out.println(result);
    }
}
