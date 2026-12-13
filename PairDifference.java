import java.util.*;

public class PairDifference {

    public static void main(String[] args) {

        int[] a = {1, 5, 3, 4, 2};

        int difference = 2;

        HashSet<Integer> set = new HashSet<>();

        for (int num : a) {

            if (set.contains(num - difference)) {
                System.out.println(
                    "(" + (num - difference) + ", " + num + ")"
                );
            }

            if (set.contains(num + difference)) {
                System.out.println(
                    "(" + num + ", " + (num + difference) + ")"
                );
            }

            set.add(num);
        }
    }
}