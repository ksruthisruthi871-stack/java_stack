
import java.util.*;

public class UnionOfArrays {
    public static void main(String[] args) {

        int[] a = {1, 2, 3};
        int[] b = {2, 3, 4};

        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for (int num : a) {
            set.add(num);
        }

        for (int num : b) {
            set.add(num);
        }

        System.out.println(set);
    }
}
