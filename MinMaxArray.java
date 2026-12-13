public class MinMaxArray {

    public static void main(String[] args) {

        int[] a = {10, 5, 20, 8, 15};

        int min = a[0];
        int max = a[0];

        for (int i = 1; i < a.length; i++) {

            if (a[i] < min) {
                min = a[i];
            }

            if (a[i] > max) {
                max = a[i];
            }
        }

        System.out.println("Smallest = " + min);
        System.out.println("Greatest = " + max);
    }
}