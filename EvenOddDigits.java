public class EvenOddDigits {

    public static void main(String[] args) {

        int n = 123456;

        int even = 0;
        int odd = 0;

        if (n < 0) {
            n = -n;
        }

        if (n == 0) {
            even = 1;
        }

        while (n > 0) {

            int digit = n % 10;

            if (digit % 2 == 0) {
                even++;
            } else {
                odd++;
            }

            n = n / 10;
        }

        System.out.println("Even Digits: " + even);
        System.out.println("Odd Digits: " + odd);
    }
}