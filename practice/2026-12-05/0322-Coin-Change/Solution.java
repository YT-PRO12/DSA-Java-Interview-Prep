import java.util.Arrays;

class Solution {
    public int coinChange(int[] coins, int amount) {
        if (amount < 0) {
            return -1;
        }

        int unreachable = amount + 1;
        int[] minimumCoins = new int[amount + 1];
        Arrays.fill(minimumCoins, unreachable);
        minimumCoins[0] = 0;

        // Iterate values upward so each coin can be reused.
        for (int coin : coins) {
            if (coin <= 0) {
                continue;
            }
            for (int value = coin; value <= amount; value++) {
                if (minimumCoins[value - coin] != unreachable) {
                    minimumCoins[value] = Math.min(
                            minimumCoins[value],
                            minimumCoins[value - coin] + 1);
                }
            }
        }

        return minimumCoins[amount] == unreachable
                ? -1
                : minimumCoins[amount];
    }
}
