public class LongestWord {

    public static void main(String[] args) {

        String s = "Java programming language";

        String[] words = s.trim().split("\\s+");

        String longest = words[0];

        for (int i = 1; i < words.length; i++) {

            if (words[i].length() > longest.length()) {

                longest = words[i];
            }
        }

        System.out.println("Longest Word: " + longest);
    }
}