import java.util.*;

public class SortByFrequency {

    public static void main(String[] args) {

        String s = "banana";

        HashMap<Character, Integer> map = new HashMap<>();

        // Count character frequency
        for (char ch : s.toCharArray()) {

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Convert map entries into a list
        ArrayList<Map.Entry<Character, Integer>> list =
            new ArrayList<>(map.entrySet());

        // Sort by frequency and alphabetically
        Collections.sort(list, (a, b) -> {

            if (!a.getValue().equals(b.getValue())) {
                return b.getValue() - a.getValue();
            }

            return Character.compare(a.getKey(), b.getKey());
        });

        StringBuilder result = new StringBuilder();

        for (Map.Entry<Character, Integer> entry : list) {

            for (int i = 0; i < entry.getValue(); i++) {

                result.append(entry.getKey());
            }
        }

        System.out.println(result);
    }
}