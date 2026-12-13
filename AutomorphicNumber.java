
public class AutomorphicNumber {
    public static void main(String[] args) {

        int n = 25;

        int square = n * n;

        int temp = n;
        int count = 0;

        if (n == 0) {
            count = 1;
        }

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        int divisor = 1;

        for (int i = 1; i <= count; i++) {
            divisor = divisor * 10;
        }

        if (square % divisor == n) {
            System.out.println("Automorphic");
        } else {
            System.out.println("Not Automorphic");
        }
    }
}
