import java.util.*;

public class KthLargest {

    public static void main(String[] args) {

        int[] a = {3, 2, 1, 5, 6, 4};

        int k = 2;

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        HashSet<Integer> set = new HashSet<>();

        for (int num : a) {

            // Ignore duplicate elements
            if (set.contains(num)) {
                continue;
            }

            if (pq.size() < k) {

                pq.add(num);
                set.add(num);
            }

            else if (num > pq.peek()) {

                int removed = pq.poll();

                set.remove(removed);

                pq.add(num);
                set.add(num);
            }
        }

        if (pq.size() < k) {
            System.out.println("Kth largest distinct element does not exist");
        } else {
            System.out.println("Kth Largest: " + pq.peek());
        }
    }
}