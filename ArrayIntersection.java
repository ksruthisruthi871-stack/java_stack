import java.util.*;

public class ArrayIntersection {

    public static void main(String[] args) {

        int[] a = {1, 2, 2, 3, 4};

        int[] b = {2, 3, 5};

        HashSet<Integer> set = new HashSet<>();

        HashSet<Integer> result = new HashSet<>();

        // Store first array elements
        for (int num : a) {

            set.add(num);
        }

        // Find common elements
        for (int num : b) {

            if (set.contains(num)) {

                result.add(num);
            }
        }

        System.out.println(result);
    }
}