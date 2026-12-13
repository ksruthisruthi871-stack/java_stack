
import java.util.*;

public class AlternatePositiveNegative {
    public static void main(String[] args) {

        int[] a = {1, 2, -3, -4, 5, -6};

        ArrayList<Integer> positive = new ArrayList<>();
        ArrayList<Integer> negative = new ArrayList<>();

        // Separate positive and negative numbers
        for (int num : a) {

            if (num > 0) {
                positive.add(num);
            }
            else if (num < 0) {
                negative.add(num);
            }
        }

        ArrayList<Integer> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        // Add positive and negative alternately
        while (i < positive.size() && j < negative.size()) {

            result.add(positive.get(i));
            result.add(negative.get(j));

            i++;
            j++;
        }

        // Add remaining positive numbers
        while (i < positive.size()) {
            result.add(positive.get(i));
            i++;
        }

        // Add remaining negative numbers
        while (j < negative.size()) {
            result.add(negative.get(j));
            j++;
        }

        System.out.println(result);
    }
}
