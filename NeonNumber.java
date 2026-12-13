
public class NeonNumber {
    public static void main(String[] args) {

        int n = 9;

        int square = n * n;
        int sum = 0;

        int temp = square;

        while (temp > 0) {

            int digit = temp % 10;

            sum = sum + digit;

            temp = temp / 10;
        }

        if (sum == n) {
            System.out.println("Neon Number");
        } else {
            System.out.println("Not Neon Number");
        }
    }
}
