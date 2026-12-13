public class ReverseWords {

    public static void main(String[] args) {

        String s = "Java is powerful";

        String[] words = s.trim().split("\\s+");

        for (int i = words.length - 1; i >= 0; i--) {

            System.out.print(words[i] + " ");
        }
    }
}