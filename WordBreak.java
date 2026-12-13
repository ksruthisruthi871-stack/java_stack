import java.util.*;

public class WordBreak {

    public static void main(String[] args) {

        String s = "leetcode";

        String[] words = {"leet", "code"};

        HashSet<String> dictionary = new HashSet<>();

        for (String word : words) {
            dictionary.add(word);
        }

        int n = s.length();

        boolean[] dp = new boolean[n + 1];

        dp[0] = true;

        for (int i = 0; i < n; i++) {

            if (dp[i]) {

                for (int j = i + 1; j <= n; j++) {

                    String part = s.substring(i, j);

                    if (dictionary.contains(part)) {
                        dp[j] = true;
                    }
                }
            }
        }

        System.out.println(dp[n]);
    }
}