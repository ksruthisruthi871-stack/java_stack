
public class CoinChangeCombinations {
    public static void main(String[] args) {

        int[] coins = {1, 2, 5};

        int amount = 5;

        int[] dp = new int[amount + 1];

        dp[0] = 1;

        for (int i = 0; i < coins.length; i++) {

            for (int j = coins[i]; j <= amount; j++) {

                dp[j] = dp[j] + dp[j - coins[i]];
            }
        }

        System.out.println("Total Combinations = " + dp[amount]);
    }
}
