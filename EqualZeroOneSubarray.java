
import java.util.*;

public class EqualZeroOneSubarray {
    public static void main(String[] args) {

        int[] a = {0, 1, 0, 1, 1, 0};

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLength = 0;

        map.put(0, -1);

        for (int i = 0; i < a.length; i++) {

            if (a[i] == 0) {
                sum = sum - 1;
            }
            else {
                sum = sum + 1;
            }

            if (map.containsKey(sum)) {

                int length = i - map.get(sum);

                maxLength = Math.max(maxLength, length);
            }
            else {

                map.put(sum, i);
            }
        }

        System.out.println("Longest Length: " + maxLength);
    }
}
