
public class StringPermutations {

    static void permute(char[] a, int index) {

        if (index == a.length) {
            System.out.print(new String(a) + " ");
            return;
        }

        for (int i = index; i < a.length; i++) {

            char temp = a[index];
            a[index] = a[i];
            a[i] = temp;

            permute(a, index + 1);

            temp = a[index];
            a[index] = a[i];
            a[i] = temp;
        }
    }

    public static void main(String[] args) {

        String s = "abc";

        char[] a = s.toCharArray();

        permute(a, 0);
    }
}
