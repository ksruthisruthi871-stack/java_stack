public class StrongNumber {

    static int factorial(int n) {

        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        return fact;
    }

    public static void main(String[] args) {

        int n = 145;

        int original = n;
        int sum = 0;

        while (n > 0) {

            int digit = n % 10;

            sum = sum + factorial(digit);

            n = n / 10;
        }

        if (sum == original) {
            System.out.println("Strong Number");
        } else {
            System.out.println("Not Strong Number");
        }
    }
}