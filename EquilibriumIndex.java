
public class EquilibriumIndex {
    public static void main(String[] args) {

        int[] a = {1, 3, 5, 2, 2};

        int totalSum = 0;

        for (int i = 0; i < a.length; i++) {
            totalSum = totalSum + a[i];
        }

        int leftSum = 0;
        int index = -1;

        for (int i = 0; i < a.length; i++) {

            totalSum = totalSum - a[i];

            if (leftSum == totalSum) {
                index = i;
                break;
            }

            leftSum = leftSum + a[i];
        }

        System.out.println("Equilibrium Index: " + index);
    }
}
