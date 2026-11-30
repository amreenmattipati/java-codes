import java.util.HashMap;
import java.util.Map;

public class HighestFrequencyChar {
    public static void main(String[] args) {
        String text = "programming";


        HashMap<Character, Integer> frequencyMap = new HashMap<>();

        for (char ch : text.toCharArray()) {
            frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0) + 1);
        }


        char maxChar = ' ';
        int maxCount = 0;

        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxChar = entry.getKey();
            }
        }

        System.out.println("Highest frequency character: '" + maxChar + "' (appears " + maxCount + " times)");
    }
}
