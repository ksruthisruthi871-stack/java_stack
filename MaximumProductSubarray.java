
public class MaximumProductSubarray {
    public static void main(String[] args) {

        int[] a = {-2, 3, -4};

        int maxProduct = a[0];
        int minProduct = a[0];

        int result = a[0];

        for (int i = 1; i < a.length; i++) {

            if (a[i] < 0) {

                int temp = maxProduct;

                maxProduct = minProduct;
                minProduct = temp;
            }

            maxProduct = Math.max(a[i],
                                  maxProduct * a[i]);

            minProduct = Math.min(a[i],
                                  minProduct * a[i]);

            result = Math.max(result, maxProduct);
        }

        System.out.println("Maximum Product: " + result);
    }
}
