
import java.util.*;

public class FrequencySort {
    public static void main(String[] args) {

        int[] a = {4, 4, 1, 2, 2, 2, 3};

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int num : a) {

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Store distinct elements
        ArrayList<Integer> list =
            new ArrayList<>(map.keySet());

        // Sort by frequency and value
        Collections.sort(list, (x, y) -> {

            int f1 = map.get(x);
            int f2 = map.get(y);

            if (f1 != f2) {
                return Integer.compare(f1, f2);
            }

            return Integer.compare(x, y);
        });

        // Print according to frequency
        for (int num : list) {

            for (int i = 0; i < map.get(num); i++) {

                System.out.print(num + " ");
            }
        }
    }
}
