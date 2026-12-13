
import java.util.*;

public class MostFrequentWord {
    public static void main(String[] args) {

        String sentence = "Java is good and Java is powerful";

        sentence = sentence.toLowerCase();

        sentence = sentence.replaceAll("[^a-z0-9\\s]", " ");

        String[] words = sentence.trim().split("\\s+");

        HashMap<String, Integer> map = new HashMap<>();

        // Count word frequency
        for (String word : words) {

            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        String result = "";
        int max = 0;

        // Find most frequent word
        for (String word : map.keySet()) {

            int frequency = map.get(word);

            if (frequency > max) {

                max = frequency;
                result = word;
            }
            else if (frequency == max && word.compareTo(result) < 0) {

                result = word;
            }
        }

        System.out.println(result);
    }
}
