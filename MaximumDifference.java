
public class MaximumDifference {
    public static void main(String[] args) {

        int[] a = {2, 3, 10, 6, 4, 8, 1};

        int min = a[0];
        int maxDiff = 0;

        for (int i = 1; i < a.length; i++) {

            int diff = a[i] - min;

            if (diff > maxDiff) {
                maxDiff = diff;
            }

            if (a[i] < min) {
                min = a[i];
            }
        }

        System.out.println("Maximum Difference = " + maxDiff);
    }
}
