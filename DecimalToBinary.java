public class DecimalToBinary {
    public static void main(String[] args) {

        int n = 25;
        int temp = n;

        StringBuilder binary = new StringBuilder();

        if (n == 0) {
            binary.append("0");
        }

        while (n > 0) {
            int remainder = n % 2;
            binary.append(remainder);
            n = n / 2;
        }

        binary.reverse();

        System.out.println("Decimal: " + temp);
        System.out.println("Binary: " + binary);
    }
}