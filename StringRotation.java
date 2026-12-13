
public class StringRotation {
    public static void main(String[] args) {

        String s1 = "abcde";
        String s2 = "cdeab";

        if (s1.length() != s2.length()) {

            System.out.println("Not Rotation");

        } else {

            String combined = s1 + s1;

            if (combined.contains(s2)) {
                System.out.println("Rotation");
            }
            else {
                System.out.println("Not Rotation");
            }
        }
    }
}
