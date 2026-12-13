
public class MinimumSubarraySum {
    public static void main(String[] args) {

        int[] a = {2, 3, 1, 2, 4, 3};

        int target = 7;

        int left = 0;
        int sum = 0;

        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < a.length; right++) {

            sum = sum + a[right];

            while (sum >= target) {

                int length = right - left + 1;

                minLength = Math.min(minLength, length);

                sum = sum - a[left];

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            System.out.println(0);
        }
        else {
            System.out.println("Minimum Length: " + minLength);
        }
    }
}
